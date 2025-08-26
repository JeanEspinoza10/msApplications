package co.com.bancolombia.usecase.createrequest;

import co.com.bancolombia.model.applications.Applications;
import co.com.bancolombia.model.applications.gateways.ApplicationsRepository;
import co.com.bancolombia.model.loantypes.gateways.LoanTypesRepository;
import co.com.bancolombia.model.request.ApplicationRequest;
import reactor.core.publisher.Mono;


public class CreateApplicationUseCase {
    private final ApplicationsRepository applicationsRepository;
    private final LoanTypesRepository loanTypesRepository;

    public CreateApplicationUseCase(ApplicationsRepository applicationsRepository, LoanTypesRepository loanTypesRepository){
        this.applicationsRepository = applicationsRepository;
        this.loanTypesRepository = loanTypesRepository;
    }

    public Mono<Boolean> validateUser(String document){
        return Mono.just(true);
    }

    public Mono<Applications> execute(ApplicationRequest applicationRequest) {

        return loanTypesRepository.findById(applicationRequest.getLoanTypeId())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("LoanType not found with id: " + applicationRequest.getLoanTypeId())))
                .flatMap(foundLoanType -> {
                    Applications recordApp = new Applications();
                    recordApp.setAmount(applicationRequest.getAmount());
                    recordApp.setTerm(applicationRequest.getTerm());
                    recordApp.setLoanTypeId(foundLoanType.getId());
                    recordApp.setApplicationStatusId(1L);
                    recordApp.setEmail("prueba@gmail.com");
                    return applicationsRepository.save(recordApp);
                });
    }

}
