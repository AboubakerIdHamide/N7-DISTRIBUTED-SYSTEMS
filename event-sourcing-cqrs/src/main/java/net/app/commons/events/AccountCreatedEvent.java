package net.app.commons.events;

import net.app.commons.enums.AccountStatus;

public record AccountCreatedEvent(String accountId, double initialBalance, String currency,
                                  AccountStatus accountStatus) {
}
