package net.app.commons.dtos;

import net.app.query.entities.Account;
import net.app.query.entities.Operation;

import java.util.List;

public record AccountStatementDTO(Account account, List<Operation> operations) {
}
