package net.app.query.handlers;

import net.app.commons.dtos.AccountStatementDTO;
import net.app.query.entities.AccountOperation;
import net.app.query.entities.Account;
import net.app.query.queries.GetAccountStatement;
import net.app.query.queries.GetAllAccounts;
import net.app.query.queries.WatchEventQuery;
import net.app.query.repository.AccountRepository;
import net.app.query.repository.OperationRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountQueryHandler {
    private final AccountRepository accountRepository;
    private final OperationRepository operationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }

    @QueryHandler
    public List<Account> on(GetAllAccounts query) {
        return accountRepository.findAll();
    }

    @QueryHandler
    public AccountStatementDTO on(GetAccountStatement query) {
        Account account = accountRepository.findById(query.accountId())
                .orElseThrow(() -> new IllegalArgumentException("Account not found: " + query.accountId()));
        return new AccountStatementDTO(account, operationRepository.findByAccount_Id(query.accountId()));
    }

    @QueryHandler
    public AccountOperation on(WatchEventQuery query) {
        return AccountOperation.builder().build();
    }
}
