package ma.formations.graphql.dtos.transaction;

import lombok.Data;
import ma.formations.graphql.enums.TransactionType;

@Data
public class TransactionDto {

    private Long id;
    private String date;
    private Double amount;
    private TransactionType type;
    private Long bankAccountId;
}
