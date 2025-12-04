package ma.formations.graphql.dtos.transaction;

import lombok.Data;
import ma.formations.graphql.enums.TransactionType;

@Data
public class AddWirerTransferRequest {

    private String rib;
    private Double amount;
    private TransactionType type;  // CREDIT ou DEBIT
}
