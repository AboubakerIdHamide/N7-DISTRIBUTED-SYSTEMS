package net.app.query.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class AccountEventDTO {
    private String type;
    private String accountId;
    private double amount;
    private double balance;
    private String status;
}
