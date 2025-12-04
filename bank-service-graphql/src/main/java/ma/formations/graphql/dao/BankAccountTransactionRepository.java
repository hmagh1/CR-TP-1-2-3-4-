package ma.formations.graphql.dao;

import ma.formations.graphql.service.model.BankAccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface BankAccountTransactionRepository extends JpaRepository<BankAccountTransaction, Long> {

    List<BankAccountTransaction> findByBankAccountIdAndDateBetween(
            Long bankAccountId,
            Date startDate,
            Date endDate
    );
}
