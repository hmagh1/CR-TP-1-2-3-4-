package ma.formations.graphql.presentation;

import lombok.RequiredArgsConstructor;
import ma.formations.graphql.dtos.transaction.*;
import ma.formations.graphql.service.ITransactionService;
import ma.formations.graphql.service.model.GetTransactionListBo;
import org.modelmapper.ModelMapper;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class TransactionGraphqlController {

    private final ITransactionService transactionService;
    private final ModelMapper mapper;

    @MutationMapping
    public AddWirerTransferResponse addWirerTransfer(@Argument AddWirerTransferRequest dto) {
        return transactionService.addWirerTransfer(dto);
    }

    @QueryMapping
    public List<TransactionDto> getTransactions(@Argument GetTransactionListRequest dto) {

        // Conversion Request → BO
        GetTransactionListBo bo = mapper.map(dto, GetTransactionListBo.class);

        return transactionService.getTransactions(bo);
    }
}
