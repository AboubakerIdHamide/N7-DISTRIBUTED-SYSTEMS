package net.app.commons.dtos;

public record DebitAccountRequestDTO(String accountId, double amount, String currency) {
}
