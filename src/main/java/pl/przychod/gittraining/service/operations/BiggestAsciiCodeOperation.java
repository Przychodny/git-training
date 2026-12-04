package pl.przychod.gittraining.service.operations;

import org.springframework.stereotype.Service;
import pl.przychod.gittraining.model.Request;
import pl.przychod.gittraining.model.Response;

import java.util.Comparator;

import static pl.przychod.gittraining.service.operations.StringOperationSupport.strings;

@Service("find-string-with-the-biggest-ascii-code")
public class BiggestAsciiCodeOperation implements StringOperation {

    @Override
    public Response<String> execute(Request<?> request) {
        String result = strings(request)
                .max(Comparator.comparingInt(word -> word.chars().sum()))
                .orElseThrow();
        return new Response<>(result);
    }
}
