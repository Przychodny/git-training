package pl.przychod.gittraining.service.operations;

import pl.przychod.gittraining.model.Request;
import pl.przychod.gittraining.model.Response;

public interface StringOperation {

    Response<?> execute(Request<?> request);
}
