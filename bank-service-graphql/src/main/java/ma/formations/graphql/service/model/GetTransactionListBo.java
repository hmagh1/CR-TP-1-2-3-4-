package ma.formations.graphql.service.model;

import lombok.Data;

import java.util.Date;

@Data
public class GetTransactionListBo {

    private Long bankAccountId;

    private Date startDate;

    private Date endDate;
}
