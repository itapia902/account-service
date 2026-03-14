package com.ivan.accountservice.application.account.commands.createaccount;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateAccountCommand(
        UUID clientId,
        String accountNumber,
        String accountType,
        BigDecimal initialBalance,
        Boolean status
) {
}