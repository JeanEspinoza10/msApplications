package co.com.bancolombia.api.utils;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import reactor.core.publisher.Mono;


public class ValidationUtils {

    private ValidationUtils() {}

    public static <T> Mono<T> validateOrError(T body, Validator validator) {
        var violations = validator.validate(body);
        if (!violations.isEmpty()) {
            var errors = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .toList();
            String errorMessage = String.join(", ", errors);
            return Mono.error(new IllegalArgumentException(errorMessage));
        }
        return Mono.just(body);
    }
}
