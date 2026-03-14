package com.ivan.accountservice.presentation.contracts.response.account;

import java.util.List;

public record AccountsResponse(List<AccountResponse> accounts) {
}
