package co.com.bancolombia.api.mapper;

import co.com.bancolombia.api.request.ApplicationBody;
import co.com.bancolombia.model.request.ApplicationRequest;

public class ApplicationBodyMapper {
    private ApplicationBodyMapper() {}

    public static ApplicationRequest toRequest(ApplicationBody body) {
        if (body == null) {
            return null;
        }

        return ApplicationRequest.builder()
                .document(body.getDocument())
                .amount(body.getAmount())
                .term(body.getTerm())
                .loanTypeId(body.getLoanTypeId())
                .build();
    }
}
