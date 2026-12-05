package net.app.query.controllers;

import net.app.commons.dtos.AccountStatementDTO;
import net.app.query.dtos.AccountEventDTO;
import net.app.query.entities.Account;
import net.app.query.queries.GetAccountStatement;
import net.app.query.queries.GetAllAccounts;
import net.app.query.queries.WatchAccountEvents;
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
@RequestMapping("/query/accounts")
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

    @GetMapping(value = "/watch", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<AccountEventDTO> watchAccountEvents() {
        SubscriptionQueryResult<AccountEventDTO, AccountEventDTO> result = queryGateway.subscriptionQuery(
                new WatchAccountEvents(),
                ResponseTypes.instanceOf(AccountEventDTO.class),
                ResponseTypes.instanceOf(AccountEventDTO.class));
        return result.initialResult().concatWith(result.updates()).doFinally(signal -> result.close());
    }
}
