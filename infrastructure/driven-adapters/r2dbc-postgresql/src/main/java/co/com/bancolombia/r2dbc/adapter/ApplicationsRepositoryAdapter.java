package co.com.bancolombia.r2dbc.adapter;

import co.com.bancolombia.model.applications.Applications;
import co.com.bancolombia.model.applications.gateways.ApplicationsRepository;
import co.com.bancolombia.r2dbc.entity.ApplicationsEntity;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import co.com.bancolombia.r2dbc.repository.ApplicationsReactiveRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ApplicationsRepositoryAdapter extends ReactiveAdapterOperations<
        Applications,
        ApplicationsEntity,
        Long,
        ApplicationsReactiveRepository
        > implements ApplicationsRepository {

        public ApplicationsRepositoryAdapter(ApplicationsReactiveRepository repository, ObjectMapper mapper){
            super(repository, mapper, d -> mapper.map(d, Applications.class));
        }
}