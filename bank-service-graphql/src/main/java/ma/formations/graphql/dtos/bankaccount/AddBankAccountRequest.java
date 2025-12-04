package ma.formations.graphql.dtos.bankaccount;

import lombok.Data;

@Data
public class AddBankAccountRequest {

    private String rib;
    private Double balance;
    private String identity; // identité du client propriétaire du compte
}
