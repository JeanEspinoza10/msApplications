package co.com.bancolombia.r2dbc.mapper;

import co.com.bancolombia.model.applications.Applications;
import co.com.bancolombia.model.applicationstatus.ApplicationStatus;
import co.com.bancolombia.model.loantypes.LoanTypes;
import co.com.bancolombia.r2dbc.entity.ApplicationsEntity;

public class ApplicationsMapper {

    private ApplicationsMapper() {
    }

    // De dominio a entidad (para guardar en BD)
    public static ApplicationsEntity toEntity(Applications app) {
        if (app == null) {
            return null;
        }

        return ApplicationsEntity.builder()
                .id(app.getId())
                .amount(app.getAmount())
                .term(app.getTerm())
                .email(app.getEmail())
                .applicationStatusId(app.getApplicationStatusId())
                .loanTypeId(app.getLoanTypeId())
                .build();
    }

    // De entidad a dominio (para leer desde BD)
    public static Applications toDomain(ApplicationsEntity entity) {
        if (entity == null) {
            return null;
        }
        return Applications.builder()
                .id(entity.getId())
                .amount(entity.getAmount())
                .term(entity.getTerm())
                .email(entity.getEmail())
                .applicationStatusId(entity.getApplicationStatusId())
                .loanTypeId(entity.getLoanTypeId())
                .build();
    }
}
