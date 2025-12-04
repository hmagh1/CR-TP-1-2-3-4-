package ma.formations.graphql.service;

import ma.formations.graphql.dtos.bankaccount.*;

import java.util.List;

public interface IBankAccountService {

    List<BankAccountDto> getBankAccounts();

    BankAccountDto getBankAccountByRib(String rib);

    AddBankAccountResponse addBankAccount(AddBankAccountRequest request);
}
