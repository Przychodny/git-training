package pl.przychod.gittraining.service.operations;

import org.springframework.stereotype.Service;
import pl.przychod.gittraining.model.Request;
import pl.przychod.gittraining.model.Response;

import java.util.List;
import java.util.Objects;

import static pl.przychod.gittraining.service.operations.StringOperationSupport.strings;

@Service("find-strings-with-containing-only-numbers")
public class FindStringWithContainingOnlyNumbers implements StringOperation {

    @Override
    public Response<List<String>> execute(Request<?> request) {
        List<String> result = strings(request)
                .filter(Objects::nonNull)
                .filter(this::hasOnlyNumbers)
                .toList();
        return new Response<>(result);
    }

    private boolean hasOnlyNumbers(String string) {
        return string.matches("^-?\\d+(\\.\\d+)?$");
    }
}
