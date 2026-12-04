package pl.przychod.gittraining.service.operations;

import org.springframework.stereotype.Service;
import pl.przychod.gittraining.model.Request;
import pl.przychod.gittraining.model.Response;

import java.util.Comparator;

import static pl.przychod.gittraining.service.operations.StringOperationSupport.strings;

@Service("find-string-with-the-most-letters-a")
public class MostLettersAOperation implements StringOperation {

    @Override
    public Response<String> execute(Request<?> request) {
        String result = strings(request)
                .max(Comparator.comparingLong(word -> word.chars().filter(c -> c == 'a').count()))
                .orElseThrow();
        return new Response<>(result);
    }
}
