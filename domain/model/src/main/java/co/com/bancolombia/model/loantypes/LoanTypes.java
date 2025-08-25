package co.com.bancolombia.model.loantypes;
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
public class LoanTypes {
    private final Long id;
    private final String name;
    private final BigDecimal minimumAmount;
    private final BigDecimal maximumAmount;
    private final BigDecimal interestRate;
    private final boolean automaticValidation;
}
