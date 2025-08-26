package co.com.bancolombia.r2dbc.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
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
@Table("requests")
public class ApplicationsEntity {

    @Id
    private Long id;

    private BigDecimal amount;

    private Integer term;

    private String email;

    @Column("id_request_state")
    private Long applicationStatusId;

    @Column("id_loan_type")
    private Long loanTypeId;

}