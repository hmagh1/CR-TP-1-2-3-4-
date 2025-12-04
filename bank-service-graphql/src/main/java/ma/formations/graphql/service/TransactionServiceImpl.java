package ma.formations.graphql.service;

import lombok.RequiredArgsConstructor;
import ma.formations.graphql.dao.BankAccountRepository;
import ma.formations.graphql.dao.BankAccountTransactionRepository;
import ma.formations.graphql.dtos.transaction.*;
import ma.formations.graphql.enums.TransactionType;
import ma.formations.graphql.service.exception.BusinessException;
import ma.formations.graphql.service.model.BankAccount;
import ma.formations.graphql.service.model.BankAccountTransaction;
import ma.formations.graphql.service.model.GetTransactionListBo;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements ITransactionService {

    private final BankAccountRepository bankAccountRepository;
    private final BankAccountTransactionRepository transactionRepository;
    private final ModelMapper mapper;

    @Override
    public AddWirerTransferResponse addWirerTransfer(AddWirerTransferRequest request) {

        BankAccount account = bankAccountRepository.findByRib(request.getRib());
        if (account == null) {
            throw new BusinessException("Compte introuvable pour virement");
        }

        if (request.getType() == TransactionType.DEBIT && account.getBalance() < request.getAmount()) {
            throw new BusinessException("Solde insuffisant pour effectuer le débit");
        }

        // Mise à jour du solde
        if (request.getType() == TransactionType.DEBIT) {
            account.setBalance(account.getBalance() - request.getAmount());
        } else {
            account.setBalance(account.getBalance() + request.getAmount());
        }

        bankAccountRepository.save(account);

        // Enregistrer la transaction
        BankAccountTransaction trx = BankAccountTransaction.builder()
                .amount(request.getAmount())
                .date(new Date())
                .type(request.getType())
                .bankAccount(account)
                .build();

        transactionRepository.save(trx);

        AddWirerTransferResponse response = new AddWirerTransferResponse();
        response.setTransaction(mapper.map(trx, TransactionDto.class));
        response.setMessage("Virement effectué avec succès");

        return response;
    }

    @Override
    public List<TransactionDto> getTransactions(GetTransactionListBo dto) {

        List<BankAccountTransaction> list =
                transactionRepository.findByBankAccountIdAndDateBetween(
                        dto.getBankAccountId(),
                        dto.getStartDate(),
                        dto.getEndDate()
                );

        return list.stream()
                .map(trx -> mapper.map(trx, TransactionDto.class))
                .toList();
    }
}
