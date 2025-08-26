package co.com.bancolombia.model.applications;
import co.com.bancolombia.model.loantypes.LoanTypes;
import co.com.bancolombia.model.applicationstatus.ApplicationStatus;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Applications {
    private Long id;
    private BigDecimal amount;
    private Integer term;
    private String email;

    private Long applicationStatusId;
    private Long loanTypeId;

}
