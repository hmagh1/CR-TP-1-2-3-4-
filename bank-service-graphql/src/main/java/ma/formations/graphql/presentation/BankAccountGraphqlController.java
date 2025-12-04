package ma.formations.graphql.presentation;

import lombok.RequiredArgsConstructor;
import ma.formations.graphql.dtos.bankaccount.*;
import ma.formations.graphql.service.IBankAccountService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BankAccountGraphqlController {

    private final IBankAccountService bankAccountService;

    @QueryMapping
    public List<BankAccountDto> bankAccounts() {
        return bankAccountService.getBankAccounts();
    }

    @QueryMapping
    public BankAccountDto bankAccountByRib(@Argument String rib) {
        return bankAccountService.getBankAccountByRib(rib);
    }

    @MutationMapping
    public AddBankAccountResponse addBankAccount(@Argument AddBankAccountRequest dto) {
        return bankAccountService.addBankAccount(dto);
    }
}
