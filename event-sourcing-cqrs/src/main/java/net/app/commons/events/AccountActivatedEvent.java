package net.app.commons.events;

import net.app.commons.enums.AccountStatus;

public record AccountActivatedEvent(String accountId, AccountStatus status) {
}
