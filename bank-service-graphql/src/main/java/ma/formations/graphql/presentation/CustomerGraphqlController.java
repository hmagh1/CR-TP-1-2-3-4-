package ma.formations.graphql.presentation;

import lombok.RequiredArgsConstructor;
import ma.formations.graphql.dtos.customer.*;
import ma.formations.graphql.service.ICustomerService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CustomerGraphqlController {

    private final ICustomerService customerService;

    @QueryMapping
    public List<CustomerDto> customers() {
        return customerService.getCustomers();
    }

    @QueryMapping
    public CustomerDto customerByIdentity(@Argument String identity) {
        return customerService.getCustomerByIdentity(identity);
    }

    @MutationMapping
    public AddCustomerResponse addCustomer(@Argument AddCustomerRequest dto) {
        return customerService.addCustomer(dto);
    }

    @MutationMapping
    public UpdateCustomerResponse updateCustomer(@Argument UpdateCustomerRequest dto) {
        return customerService.updateCustomer(dto);
    }

    @MutationMapping
    public Boolean deleteCustomer(@Argument Long id) {
        return customerService.deleteCustomer(id);
    }
}
