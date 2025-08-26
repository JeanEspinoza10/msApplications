package co.com.bancolombia.api.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationBody {

    @NotBlank(message = "The document is required")
    private String document;

    @NotNull(message = "The amount is required")
    @Min(value = 1, message = "The amount must be greater than 0")
    private BigDecimal amount;

    @NotNull(message = "The term is required")
    @Min(value = 1, message = "The term must be greater than 0")
    private Integer term;

    @NotNull(message = "The loan type is required")
    private Long loanTypeId;
}
