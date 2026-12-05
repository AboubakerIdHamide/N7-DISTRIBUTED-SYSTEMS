package net.app.command.commands;

import net.app.commons.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateAccountStatusCommand(@TargetAggregateIdentifier String id, AccountStatus accountStatus) {
}
