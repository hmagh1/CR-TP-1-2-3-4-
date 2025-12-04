package ma.formations.graphql.dtos.transaction;

import lombok.Data;

@Data
public class GetTransactionListRequest {

    private Long bankAccountId;
    private String startDate;
    private String endDate;
}
