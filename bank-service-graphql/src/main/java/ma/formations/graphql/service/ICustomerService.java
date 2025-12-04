package ma.formations.graphql.service;

import ma.formations.graphql.dtos.customer.*;

import java.util.List;

public interface ICustomerService {

    List<CustomerDto> getCustomers();

    CustomerDto getCustomerByIdentity(String identity);

    AddCustomerResponse addCustomer(AddCustomerRequest request);

    UpdateCustomerResponse updateCustomer(UpdateCustomerRequest request);

    Boolean deleteCustomer(Long id);
}
