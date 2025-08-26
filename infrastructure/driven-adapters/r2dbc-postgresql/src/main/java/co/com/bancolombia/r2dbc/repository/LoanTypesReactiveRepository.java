package co.com.bancolombia.r2dbc.repository;

import co.com.bancolombia.r2dbc.entity.LoanTypesEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface LoanTypesReactiveRepository extends
        ReactiveCrudRepository<LoanTypesEntity, Long>,
        ReactiveQueryByExampleExecutor<LoanTypesEntity>{

}
