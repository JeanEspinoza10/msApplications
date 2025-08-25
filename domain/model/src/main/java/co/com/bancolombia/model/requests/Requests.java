package co.com.bancolombia.model.requests;
import co.com.bancolombia.model.loantypes.LoanTypes;
import co.com.bancolombia.model.requeststatus.RequestStatus;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
//import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Requests {
    private final Long id;
    private final BigDecimal amount;
    private final Integer term;
    private final String email;

    private final RequestStatus requestStatus;
    private final LoanTypes loanTypes;


}
