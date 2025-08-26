package co.com.bancolombia.api;

import co.com.bancolombia.api.mapper.ApplicationBodyMapper;
import co.com.bancolombia.api.request.ApplicationBody;
import co.com.bancolombia.api.utils.ValidationUtils;
import co.com.bancolombia.usecase.createrequest.CreateApplicationUseCase;
import jakarta.validation.Validator;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
public class Handler {

    private final Validator validator;
    private final CreateApplicationUseCase createApplicationUseCase;
    public Handler(Validator validator, CreateApplicationUseCase createApplicationUseCase) {
        this.validator = validator;
        this.createApplicationUseCase = createApplicationUseCase;
    }

    public Mono<ServerResponse> listenPOSTUseCase(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(ApplicationBody.class)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Request body is missing")))
                .flatMap(body ->  ValidationUtils.validateOrError(body, validator))
                .flatMap(validBody ->createApplicationUseCase.execute(ApplicationBodyMapper.toRequest(validBody))
                .flatMap(res ->ServerResponse.ok().bodyValue("Okey" + res.getId()))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(Map.of("error", e.getMessage()))));
    }
}
