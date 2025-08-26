package co.com.bancolombia.r2dbc.repository;

import co.com.bancolombia.r2dbc.entity.ApplicationsEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;

public interface ApplicationsReactiveRepository extends
        ReactiveCrudRepository<ApplicationsEntity, Long>,
        ReactiveQueryByExampleExecutor<ApplicationsEntity> {
}