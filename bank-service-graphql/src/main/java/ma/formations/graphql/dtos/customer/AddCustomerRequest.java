package ma.formations.graphql.dtos.customer;

import lombok.Data;

@Data
public class AddCustomerRequest {

    private String identity;
    private String firstName;
    private String lastName;
}
