package com.ivan.accountservice.application.account.commands.updateaccount;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateAccountCommand(
        UUID accountId,
        String accountNumber,
        String accountType,
        BigDecimal initialBalance,
        Boolean status
) {
}