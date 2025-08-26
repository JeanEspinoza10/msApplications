package co.com.bancolombia.model.request;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationRequest {

    private String document;
    private BigDecimal amount;
    private Integer term;
    private Long loanTypeId;
}
