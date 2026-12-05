package net.app.query.handlers;

import net.app.commons.events.AccountActivatedEvent;
import net.app.commons.events.AccountCreatedEvent;
import net.app.commons.events.AccountCreditedEvent;
import net.app.commons.events.AccountDebitedEvent;
import net.app.commons.events.AccountStatusUpdatedEvent;
import net.app.query.dtos.AccountEventDTO;
import net.app.query.entities.Account;
import net.app.query.entities.Operation;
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
        emit(event, account, event.initialBalance());
    }

    @EventHandler
    public void on(AccountActivatedEvent event) {
        Account account = findAccount(event.accountId());
        account.setStatus(net.app.commons.enums.AccountStatus.ACTIVATED);
        accountRepository.save(account);
        emit(event, account, 0);
    }

    @EventHandler
    public void on(AccountStatusUpdatedEvent event) {
        Account account = findAccount(event.accountId());
        account.setStatus(event.toStatus());
        accountRepository.save(account);
        emit(event, account, 0);
    }

    @EventHandler
    public void on(AccountCreditedEvent event, EventMessage<?> message) {
        applyOperation(event, event.accountId(), event.amount(), OperationType.CREDIT, message);
    }

    @EventHandler
    public void on(AccountDebitedEvent event, EventMessage<?> message) {
        applyOperation(event, event.accountId(), event.amount(), OperationType.DEBIT, message);
    }

    private void applyOperation(Object sourceEvent, String accountId, double amount,
                                OperationType type, EventMessage<?> message) {
        Account account = findAccount(accountId);
        Operation operation = Operation.builder()
                .date(message.getTimestamp())
                .amount(amount)
                .type(type)
                .account(account)
                .build();
        operationRepository.save(operation);
        account.setBalance(type == OperationType.CREDIT
                ? account.getBalance() + amount
                : account.getBalance() - amount);
        accountRepository.save(account);
        emit(sourceEvent, account, amount);
    }

    private Account findAccount(String accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalStateException("Account not found in query model: " + accountId));
    }

    private void emit(Object event, Account account, double amount) {
        AccountEventDTO update = AccountEventDTO.builder()
                .type(event.getClass().getSimpleName())
                .accountId(account.getId())
                .balance(account.getBalance())
                .amount(amount)
                .status(account.getStatus().name())
                .build();
        queryUpdateEmitter.emit(query -> true, update);
    }
}
