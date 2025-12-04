package ma.formations.graphql.dtos.transaction;

import lombok.Data;

@Data
public class AddWirerTransferResponse {

    private TransactionDto transaction;
    private String message;
}
