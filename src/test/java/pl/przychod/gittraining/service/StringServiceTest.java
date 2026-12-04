package pl.przychod.gittraining.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import pl.przychod.gittraining.model.Request;
import pl.przychod.gittraining.model.Response;
import pl.przychod.gittraining.service.operations.StringOperation;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class StringServiceTest {

    @Autowired
    private StringService service;

    @Test
    void dispatchesOperationsUsingTheirExistingNames() {
        Request<List<String>> request = new Request<>(List.of("aaa", "zzy"));
        assertEquals("zzy", service.execute(request, "find-string-with-the-biggest-ascii-code").getContent());
        assertEquals("aaa", service.execute(request, "find-string-with-the-most-letters-a").getContent());
        Request<List<String>> numbers = new Request<>(Arrays.asList(null, "123", "-2.5", "a1", "", "1."));
        assertEquals(List.of("123", "-2.5"),
                service.execute(numbers, "find-strings-with-containing-only-numbers").getContent());
    }

    @Test
    void operationsPreserveNullFilteringAndFirstResultOnTies() {
        Request<List<String>> request = new Request<>(Arrays.asList(null, "ab", "ba"));
        assertEquals("ab", service.execute(request, "find-string-with-the-biggest-ascii-code").getContent());
        assertEquals("ab", service.execute(request, "find-string-with-the-most-letters-a").getContent());
        assertEquals("aa", service.execute(new Request<>(List.of("AAA", "aa")),
                "find-string-with-the-most-letters-a").getContent());
    }

    @Test
    void emptyOrNullContentHasNoResult() {
        assertThrows(NoSuchElementException.class,
                () -> service.execute(new Request<>(null), "find-string-with-the-biggest-ascii-code"));
        assertThrows(NoSuchElementException.class,
                () -> service.execute(new Request<>(Arrays.asList(null, null)), "find-string-with-the-most-letters-a"));
        assertEquals(List.of(), service.execute(new Request<>(null),
                "find-strings-with-containing-only-numbers").getContent());
    }

    @Test
    void unsupportedOperationIncludesItsNameEvenWhenNull() {
        assertEquals("Unsupported operation: unknown", assertThrows(IllegalArgumentException.class,
                () -> service.execute(new Request<>(List.of()), "unknown")).getMessage());
        assertEquals("Unsupported operation: null", assertThrows(IllegalArgumentException.class,
                () -> service.execute(new Request<>(List.of()), null)).getMessage());
    }

    @Test
    void rejectsContentThatIsNotAListOfStrings() {
        assertThrows(IllegalArgumentException.class,
                () -> service.execute(new Request<>("text"), "find-string-with-the-biggest-ascii-code"));
        assertThrows(IllegalArgumentException.class,
                () -> service.execute(new Request<>(List.of("text", 1)), "find-string-with-the-most-letters-a"));
    }

    @Test
    void delegatesRequestAndResponseWithoutAssumingContentTypes() {
        Request<Integer> request = new Request<>(42);
        Response<List<Integer>> response = new Response<>(List.of(42));
        StringOperation operation = actual -> {
            assertSame(request, actual);
            return response;
        };
        StringService customService = new StringService(Map.of("custom", operation));

        assertSame(response, customService.execute(request, "custom"));
        assertEquals("Unsupported operation: null", assertThrows(IllegalArgumentException.class,
                () -> customService.execute(request, null)).getMessage());
    }
}
