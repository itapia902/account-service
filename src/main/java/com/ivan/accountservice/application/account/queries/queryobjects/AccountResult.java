package com.ivan.accountservice.application.account.queries.queryobjects;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountResult(
        UUID accountId,
        UUID clientId,
        String accountNumber,
        String accountType,
        BigDecimal initialBalance,
        BigDecimal currentBalance,
        Boolean status
) {
}