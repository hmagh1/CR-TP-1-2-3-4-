package ma.formations.graphql.dtos.customer;

import lombok.Data;

@Data
public class CustomerDto {

    private Long id;
    private String identity;
    private String firstName;
    private String lastName;
}
