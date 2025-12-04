package ma.formations.graphql.service;

import ma.formations.graphql.dtos.transaction.*;
import ma.formations.graphql.service.model.GetTransactionListBo;

import java.util.List;

public interface ITransactionService {

    AddWirerTransferResponse addWirerTransfer(AddWirerTransferRequest request);

    List<TransactionDto> getTransactions(GetTransactionListBo dto);
}
