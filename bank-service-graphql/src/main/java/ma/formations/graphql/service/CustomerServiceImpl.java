package ma.formations.graphql.service;

import lombok.RequiredArgsConstructor;
import ma.formations.graphql.dao.CustomerRepository;
import ma.formations.graphql.dtos.customer.*;
import ma.formations.graphql.service.exception.BusinessException;
import ma.formations.graphql.service.model.Customer;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements ICustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper mapper;

    @Override
    public List<CustomerDto> getCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(customer -> mapper.map(customer, CustomerDto.class))
                .toList();
    }

    @Override
    public CustomerDto getCustomerByIdentity(String identity) {
        Customer customer = customerRepository.findByIdentity(identity);
        if (customer == null) {
            throw new BusinessException("Client non trouvé avec l'identité : " + identity);
        }
        return mapper.map(customer, CustomerDto.class);
    }

    @Override
    public AddCustomerResponse addCustomer(AddCustomerRequest request) {

        Customer existing = customerRepository.findByIdentity(request.getIdentity());
        if (existing != null) {
            throw new BusinessException("Identité déjà existante : " + request.getIdentity());
        }

        Customer customer = mapper.map(request, Customer.class);
        customer = customerRepository.save(customer);

        AddCustomerResponse response = new AddCustomerResponse();
        response.setCustomer(mapper.map(customer, CustomerDto.class));
        response.setMessage("Client créé avec succès");

        return response;
    }

    @Override
    public UpdateCustomerResponse updateCustomer(UpdateCustomerRequest request) {

        Customer customer = customerRepository.findByIdentity(request.getIdentity());
        if (customer == null) {
            throw new BusinessException("Client introuvable pour mise à jour");
        }

        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customerRepository.save(customer);

        UpdateCustomerResponse response = new UpdateCustomerResponse();
        response.setCustomer(mapper.map(customer, CustomerDto.class));
        response.setMessage("Client mis à jour avec succès");

        return response;
    }

    @Override
    public Boolean deleteCustomer(Long id) {

        if (!customerRepository.existsById(id)) {
            throw new BusinessException("Client introuvable : " + id);
        }

        customerRepository.deleteById(id);
        return true;
    }
}
