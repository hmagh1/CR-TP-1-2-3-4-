package ma.formations.graphql.service;

import lombok.RequiredArgsConstructor;
import ma.formations.graphql.dao.BankAccountRepository;
import ma.formations.graphql.dao.CustomerRepository;
import ma.formations.graphql.dtos.bankaccount.*;
import ma.formations.graphql.enums.AccountStatus;
import ma.formations.graphql.service.exception.BusinessException;
import ma.formations.graphql.service.model.BankAccount;
import ma.formations.graphql.service.model.Customer;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BankAccountServiceImpl implements IBankAccountService {

    private final BankAccountRepository bankAccountRepository;
    private final CustomerRepository customerRepository;
    private final ModelMapper mapper;

    @Override
    public List<BankAccountDto> getBankAccounts() {
        return bankAccountRepository.findAll()
                .stream()
                .map(acc -> mapper.map(acc, BankAccountDto.class))
                .toList();
    }

    @Override
    public BankAccountDto getBankAccountByRib(String rib) {
        BankAccount account = bankAccountRepository.findByRib(rib);

        if (account == null) {
            throw new BusinessException("Compte non trouvé avec RIB : " + rib);
        }

        return mapper.map(account, BankAccountDto.class);
    }

    @Override
    public AddBankAccountResponse addBankAccount(AddBankAccountRequest request) {

        BankAccount existing = bankAccountRepository.findByRib(request.getRib());
        if (existing != null) {
            throw new BusinessException("RIB déjà existant : " + request.getRib());
        }

        Customer customer = customerRepository.findByIdentity(request.getIdentity());
        if (customer == null) {
            throw new BusinessException("Client introuvable pour créer un compte");
        }

        BankAccount account = BankAccount.builder()
                .rib(request.getRib())
                .balance(request.getBalance())
                .status(AccountStatus.CREATED)
                .customer(customer)
                .build();

        bankAccountRepository.save(account);

        AddBankAccountResponse response = new AddBankAccountResponse();
        response.setBankAccount(mapper.map(account, BankAccountDto.class));
        response.setMessage("Compte créé avec succès");

        return response;
    }
}
