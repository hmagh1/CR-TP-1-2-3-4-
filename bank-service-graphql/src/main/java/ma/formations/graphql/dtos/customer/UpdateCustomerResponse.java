package ma.formations.graphql.dtos.customer;

import lombok.Data;

@Data
public class UpdateCustomerResponse {

    private CustomerDto customer;
    private String message;
}
