package com.ivan.accountservice.application.account.commands.deleteaccount;

import java.util.UUID;

public record DeleteAccountCommand(UUID accountId) {
}