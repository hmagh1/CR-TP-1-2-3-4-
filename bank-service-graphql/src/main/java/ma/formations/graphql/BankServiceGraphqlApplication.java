package ma.formations.graphql;

import ma.formations.graphql.enums.AccountStatus;
import ma.formations.graphql.enums.TransactionType;
import ma.formations.graphql.service.model.BankAccount;
import ma.formations.graphql.service.model.BankAccountTransaction;
import ma.formations.graphql.service.model.Customer;
import ma.formations.graphql.dao.CustomerRepository;
import ma.formations.graphql.dao.BankAccountRepository;
import ma.formations.graphql.dao.BankAccountTransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class BankServiceGraphqlApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankServiceGraphqlApplication.class, args);
    }

    @Bean
    CommandLineRunner initDataBase(CustomerRepository customerRepository,
                                   BankAccountRepository bankAccountRepository,
                                   BankAccountTransactionRepository transactionRepository) {

        return args -> {

            Customer c1 = Customer.builder()
                    .identity("ID001")
                    .firstName("John")
                    .lastName("Doe")
                    .build();

            Customer c2 = Customer.builder()
                    .identity("ID002")
                    .firstName("Jane")
                    .lastName("Smith")
                    .build();

            customerRepository.save(c1);
            customerRepository.save(c2);

            BankAccount acc1 = BankAccount.builder()
                    .rib("RIB001")
                    .balance(5000.0)
                    .status(AccountStatus.CREATED)
                    .customer(c1)
                    .build();

            BankAccount acc2 = BankAccount.builder()
                    .rib("RIB002")
                    .balance(12000.0)
                    .status(AccountStatus.CREATED)
                    .customer(c2)
                    .build();

            bankAccountRepository.save(acc1);
            bankAccountRepository.save(acc2);

            BankAccountTransaction t1 = BankAccountTransaction.builder()
                    .amount(500.0)
                    .date(new Date())
                    .type(TransactionType.CREDIT)
                    .bankAccount(acc1)
                    .build();

            BankAccountTransaction t2 = BankAccountTransaction.builder()
                    .amount(300.0)
                    .date(new Date())
                    .type(TransactionType.DEBIT)
                    .bankAccount(acc2)
                    .build();

            transactionRepository.save(t1);
            transactionRepository.save(t2);

            System.out.println("=== Base initialisée ❤️ ===");
        };
    }
}
