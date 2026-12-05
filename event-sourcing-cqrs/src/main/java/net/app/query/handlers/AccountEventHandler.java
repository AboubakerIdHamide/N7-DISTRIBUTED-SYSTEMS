package net.app.query.handlers;

import net.app.commons.events.AccountActivatedEvent;
import net.app.commons.events.AccountCreatedEvent;
import net.app.commons.events.AccountCreditedEvent;
import net.app.commons.events.AccountDebitedEvent;
import net.app.commons.events.AccountStatusUpdatedEvent;
import net.app.query.entities.Account;
import net.app.query.entities.AccountOperation;
import net.app.query.entities.OperationType;
import net.app.query.repository.AccountRepository;
import net.app.query.repository.OperationRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Service;

@Service
public class AccountEventHandler {
    private final AccountRepository accountRepository;
    private final OperationRepository operationRepository;
    private final QueryUpdateEmitter queryUpdateEmitter;

    public AccountEventHandler(AccountRepository accountRepository,
                               OperationRepository operationRepository,
                               QueryUpdateEmitter queryUpdateEmitter) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage<?> message) {
        Account account = Account.builder()
                .id(event.accountId())
                .balance(event.initialBalance())
                .currency(event.currency())
                .status(event.accountStatus())
                .createdAt(message.getTimestamp())
                .build();
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountActivatedEvent event) {
        Account account = findAccount(event.accountId());
        account.setStatus(event.status());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountStatusUpdatedEvent event) {
        Account account = findAccount(event.accountId());
        account.setStatus(event.status());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountDebitedEvent event, EventMessage<?> message) {
        projectOperation(event.accountId(), event.amount(), event.currency(), OperationType.DEBIT, message);
    }

    @EventHandler
    public void on(AccountCreditedEvent event, EventMessage<?> message) {
        projectOperation(event.accountId(), event.amount(), event.currency(), OperationType.CREDIT, message);
    }

    private void projectOperation(String accountId, double amount, String currency,
                                  OperationType type, EventMessage<?> message) {
        Account account = findAccount(accountId);
        AccountOperation operation = AccountOperation.builder()
                .date(message.getTimestamp())
                .amount(amount)
                .type(type)
                .currency(currency)
                .account(account)
                .build();
        AccountOperation savedOperation = operationRepository.save(operation);
        account.setBalance(type == OperationType.CREDIT
                ? account.getBalance() + amount
                : account.getBalance() - amount);
        accountRepository.save(account);
        queryUpdateEmitter.emit(query -> true, savedOperation);
    }

    private Account findAccount(String accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalStateException("Account not found in query model: " + accountId));
    }
}
