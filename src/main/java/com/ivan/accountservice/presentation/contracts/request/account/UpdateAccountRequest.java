package com.ivan.accountservice.presentation.contracts.request.account;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateAccountRequest(
        UUID accountId,
        String accountNumber,
        String accountType,
        BigDecimal initialBalance,
        Boolean status
) {
}