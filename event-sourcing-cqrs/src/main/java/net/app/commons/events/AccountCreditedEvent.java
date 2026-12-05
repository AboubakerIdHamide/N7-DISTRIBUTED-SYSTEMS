package net.app.commons.events;

public record AccountCreditedEvent(String accountId, double amount, String currency) {
}
