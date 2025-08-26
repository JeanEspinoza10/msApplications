package co.com.bancolombia.model.loantypes;
import lombok.*;
//import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanTypes {
    private  Long id;
    private  String name;
    private  BigDecimal minimumAmount;
    private  BigDecimal maximumAmount;
    private  BigDecimal interestRate;
    private  boolean automaticValidation;
}
