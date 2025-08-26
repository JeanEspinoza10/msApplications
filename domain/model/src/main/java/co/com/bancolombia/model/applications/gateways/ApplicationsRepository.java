package co.com.bancolombia.model.applications.gateways;

import co.com.bancolombia.model.applications.Applications;
import reactor.core.publisher.Mono;

public interface ApplicationsRepository {
    Mono<Applications> save(Applications applications);
}
