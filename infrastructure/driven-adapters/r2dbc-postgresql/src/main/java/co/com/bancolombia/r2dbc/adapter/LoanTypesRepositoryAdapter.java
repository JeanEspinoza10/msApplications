package co.com.bancolombia.r2dbc.adapter;

import co.com.bancolombia.model.applications.Applications;
import co.com.bancolombia.model.loantypes.LoanTypes;
import co.com.bancolombia.model.loantypes.gateways.LoanTypesRepository;
import co.com.bancolombia.r2dbc.entity.LoanTypesEntity;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import co.com.bancolombia.r2dbc.repository.ApplicationsReactiveRepository;
import co.com.bancolombia.r2dbc.repository.LoanTypesReactiveRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

@Repository
public class LoanTypesRepositoryAdapter extends ReactiveAdapterOperations<
        LoanTypes,
        LoanTypesEntity,
        Long,
        LoanTypesReactiveRepository> implements LoanTypesRepository {
    public LoanTypesRepositoryAdapter(LoanTypesReactiveRepository repository, ObjectMapper mapper){
        super(repository, mapper, d -> mapper.map(d, LoanTypes.class));
    }
}
