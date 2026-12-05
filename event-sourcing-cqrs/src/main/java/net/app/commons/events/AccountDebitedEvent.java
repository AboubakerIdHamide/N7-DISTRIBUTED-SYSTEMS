package net.app.commons.events;

public record AccountDebitedEvent(String accountId, double amount, String currency) {
}
