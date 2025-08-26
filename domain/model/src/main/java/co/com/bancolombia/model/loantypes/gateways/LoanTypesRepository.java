package co.com.bancolombia.model.loantypes.gateways;

import co.com.bancolombia.model.loantypes.LoanTypes;
import reactor.core.publisher.Mono;

public interface LoanTypesRepository {
    Mono<LoanTypes> findById(Long id);
}
