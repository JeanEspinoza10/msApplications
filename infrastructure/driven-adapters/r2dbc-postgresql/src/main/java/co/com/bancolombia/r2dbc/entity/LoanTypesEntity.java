package co.com.bancolombia.r2dbc.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table("loan_types") // nombre de la tabla en la base de datos
public class LoanTypesEntity {

    @Id
    private Long id;

    private String name;

    private BigDecimal minimumAmount;

    private BigDecimal maximumAmount;

    private BigDecimal interestRate;

    private boolean automaticValidation;
}