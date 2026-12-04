package pl.przychod.gittraining.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.przychod.gittraining.model.Request;
import pl.przychod.gittraining.model.Response;
import pl.przychod.gittraining.service.operations.StringOperation;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class StringService {

    private final Map<String, StringOperation> operations;

    public Response<?> execute(Request<?> request, String operation) {
        StringOperation selectedOperation = operation == null ? null : operations.get(operation);
        if (selectedOperation == null) {
            throw new IllegalArgumentException("Unsupported operation: " + operation);
        }
        return selectedOperation.execute(request);
    }
}
