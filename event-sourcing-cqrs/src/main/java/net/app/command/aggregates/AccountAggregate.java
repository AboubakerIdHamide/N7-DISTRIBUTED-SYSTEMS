package net.app.command.aggregates;

import net.app.command.commands.ActivateAccountCommand;
import net.app.command.commands.AddAccountCommand;
import net.app.command.commands.CreditAccountCommand;
import net.app.commons.enums.AccountStatus;
import net.app.commons.events.AccountActivatedEvent;
import net.app.commons.events.AccountCreatedEvent;
import net.app.commons.events.AccountCreditedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double currentBalance;
    private String currency;
    private AccountStatus status;

    protected AccountAggregate() {
    }

    @CommandHandler
    public AccountAggregate(AddAccountCommand command) {
        if (command.initialBalance() < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.id(), command.initialBalance(), command.currency(), AccountStatus.CREATED));
    }

    @CommandHandler
    public void handle(ActivateAccountCommand command) {
        if (status != AccountStatus.CREATED) {
            throw new IllegalStateException("Only a newly created account can be activated");
        }
        AggregateLifecycle.apply(new AccountActivatedEvent(command.id()));
    }

    @CommandHandler
    public void handle(CreditAccountCommand command) {
        if (status != AccountStatus.ACTIVATED) {
            throw new IllegalStateException("Account must be activated before it can be credited");
        }
        if (command.amount() <= 0) {
            throw new IllegalArgumentException("Credit amount must be positive");
        }
        AggregateLifecycle.apply(new AccountCreditedEvent(command.id(), command.amount()));
    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event) {
        accountId = event.accountId();
        currentBalance = event.initialBalance();
        currency = event.currency();
        status = event.accountStatus();
    }

    @EventSourcingHandler
    public void on(AccountActivatedEvent event) {
        accountId = event.accountId();
        status = AccountStatus.ACTIVATED;
    }

    @EventSourcingHandler
    public void on(AccountCreditedEvent event) {
        accountId = event.accountId();
        currentBalance += event.amount();
    }
}
