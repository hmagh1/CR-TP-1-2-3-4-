package ma.formations.graphql.dtos.bankaccount;

import lombok.Data;

@Data
public class AddBankAccountResponse {

    private BankAccountDto bankAccount;
    private String message;
}
