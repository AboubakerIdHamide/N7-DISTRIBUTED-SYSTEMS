package net.app.query.controllers;

import net.app.commons.dtos.AccountStatementDTO;
import net.app.query.entities.AccountOperation;
import net.app.query.entities.Account;
import net.app.query.queries.GetAccountStatement;
import net.app.query.queries.GetAllAccounts;
import net.app.query.queries.WatchEventQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.axonframework.queryhandling.SubscriptionQueryResult;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/account")
@CrossOrigin("*")
public class AccountQueryController {
    private final QueryGateway queryGateway;

    public AccountQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/all")
    public CompletableFuture<List<Account>> getAllAccounts() {
        return queryGateway.query(new GetAllAccounts(), ResponseTypes.multipleInstancesOf(Account.class));
    }

    @GetMapping("/statement/{accountId}")
    public CompletableFuture<AccountStatementDTO> getAccountStatement(@PathVariable String accountId) {
        return queryGateway.query(new GetAccountStatement(accountId),
                ResponseTypes.instanceOf(AccountStatementDTO.class));
    }

    @GetMapping(value = "/watch/{accountId}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<AccountOperation> watchAccountEvents(@PathVariable("accountId") String accountId) {
        return subscribeToAccountOperations(accountId);
    }

    @GetMapping(value = "/watch", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<AccountOperation> watchAllOperations() {
        return subscribeToAccountOperations(null);
    }

    private Flux<AccountOperation> subscribeToAccountOperations(String accountId) {
        SubscriptionQueryResult<AccountOperation, AccountOperation> result = queryGateway.subscriptionQuery(
                new WatchEventQuery(accountId),
                ResponseTypes.instanceOf(AccountOperation.class),
                ResponseTypes.instanceOf(AccountOperation.class));
        return result.initialResult().concatWith(result.updates()).doFinally(signal -> result.close());
    }
}
