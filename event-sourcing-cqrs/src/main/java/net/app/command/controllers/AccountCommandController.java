package net.app.command.controllers;

import net.app.command.commands.ActivateAccountCommand;
import net.app.command.commands.AddAccountCommand;
import net.app.command.commands.CreditAccountCommand;
import net.app.command.commands.DebitAccountCommand;
import net.app.command.commands.UpdateAccountStatusCommand;
import net.app.commons.dtos.ActivateAccountRequestDTO;
import net.app.commons.dtos.AddAccountRequestDTO;
import net.app.commons.dtos.CreditAccountRequestDTO;
import net.app.commons.dtos.DebitAccountRequestDTO;
import net.app.commons.dtos.UpdateAccountStatusRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
@CrossOrigin("*")
public class AccountCommandController {
    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addAccount(@RequestBody AddAccountRequestDTO request) {
        return commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(), request.initialBalance(), request.currency()));
    }

    @PostMapping("/activate")
    public CompletableFuture<String> activateAccount(@RequestBody ActivateAccountRequestDTO request) {
        return commandGateway.send(new ActivateAccountCommand(request.accountId()));
    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO request) {
        return commandGateway.send(new CreditAccountCommand(request.accountId(), request.amount()));
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO request) {
        return commandGateway.send(new DebitAccountCommand(request.accountId(), request.amount()));
    }

    @PostMapping("/updateStatus")
    public CompletableFuture<String> updateAccountStatus(@RequestBody UpdateAccountStatusRequestDTO request) {
        return commandGateway.send(new UpdateAccountStatusCommand(request.accountId(), request.accountStatus()));
    }

    @GetMapping("/events/{accountId}")
    public Stream<?> accountEvents(@PathVariable String accountId) {
        return eventStore.readEvents(accountId).asStream();
    }

    @ExceptionHandler(Exception.class)
    public String handleException(Exception exception) {
        return exception.getMessage();
    }
}
