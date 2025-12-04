package ma.formations.graphql.dtos.bankaccount;

import lombok.Data;
import ma.formations.graphql.enums.AccountStatus;

@Data
public class BankAccountDto {

    private Long id;
    private String rib;
    private Double balance;
    private AccountStatus status;
    private Long customerId;
}
