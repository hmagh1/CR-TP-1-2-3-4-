package ma.formations.graphql.dtos.customer;

import lombok.Data;

@Data
public class AddCustomerResponse {

    private CustomerDto customer;
    private String message;
}
