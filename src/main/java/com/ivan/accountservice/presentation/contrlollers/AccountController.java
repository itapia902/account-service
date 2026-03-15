package com.ivan.accountservice.presentation.contrlollers;

import com.ivan.accountservice.application.account.commands.updateaccount.UpdateAccountCommand;
import com.ivan.accountservice.application.account.commands.updateaccount.UpdateAccountCommandHandler;
import com.ivan.accountservice.application.account.commands.deleteaccount.DeleteAccountCommand;
import com.ivan.accountservice.application.account.commands.deleteaccount.DeleteAccountCommandHandler;
import com.ivan.accountservice.application.account.queries.getaccountbyId.GetAccountByIdQuery;
import com.ivan.accountservice.application.account.queries.getaccountbyId.GetAccountByIdQueryHandler;
import com.ivan.accountservice.application.account.queries.queryobjects.AccountResult;
import com.ivan.accountservice.application.account.queries.queryobjects.AccountsResult;
import com.ivan.accountservice.presentation.contracts.request.account.UpdateAccountRequest;

import java.util.List;
import java.util.UUID;
import com.ivan.accountservice.application.account.commands.createaccount.CreateAccountCommand;
import com.ivan.accountservice.application.account.commands.createaccount.CreateAccountCommandHandler;
import com.ivan.accountservice.presentation.contracts.request.account.CreateAccountRequest;
import com.ivan.accountservice.presentation.contracts.response.account.AccountResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ivan.accountservice.application.account.queries.getallaccounts.GetAllAccountsQuery;
import com.ivan.accountservice.application.account.queries.getallaccounts.GetAllAccountsQueryHandler;
import com.ivan.accountservice.presentation.contracts.response.account.AccountsResponse;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/cuentas")
public class AccountController {

    private final CreateAccountCommandHandler createAccountCommandHandler;
    private final UpdateAccountCommandHandler updateAccountCommandHandler;
    private final DeleteAccountCommandHandler deleteAccountCommandHandler;
    private final GetAccountByIdQueryHandler getAccountByIdQueryHandler;
    private final GetAllAccountsQueryHandler getAllAccountsQueryHandler;

    public AccountController(
            CreateAccountCommandHandler createAccountCommandHandler,
            UpdateAccountCommandHandler updateAccountCommandHandler,
            DeleteAccountCommandHandler deleteAccountCommandHandler,
            GetAccountByIdQueryHandler getAccountByIdQueryHandler,
            GetAllAccountsQueryHandler getAllAccountsQueryHandler
    ) {
        this.createAccountCommandHandler = createAccountCommandHandler;
        this.updateAccountCommandHandler = updateAccountCommandHandler;
        this.deleteAccountCommandHandler = deleteAccountCommandHandler;
        this.getAccountByIdQueryHandler = getAccountByIdQueryHandler;
        this.getAllAccountsQueryHandler = getAllAccountsQueryHandler;
    }

    @PostMapping
    public ResponseEntity<?> createAccount(@RequestBody CreateAccountRequest request) {
        CreateAccountCommand command = new CreateAccountCommand(
                request.clientId(),
                request.accountNumber(),
                request.accountType(),
                request.initialBalance(),
                request.status()
        );

        createAccountCommandHandler.handle(command);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @PutMapping
    public ResponseEntity<?> updateAccount(@RequestBody UpdateAccountRequest request) {
        UpdateAccountCommand command = new UpdateAccountCommand(
                request.accountId(),
                request.accountNumber(),
                request.accountType(),
                request.initialBalance(),
                request.status()
        );

        updateAccountCommandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable UUID id) {
        DeleteAccountCommand command = new DeleteAccountCommand(id);
        deleteAccountCommandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable UUID id) {
        GetAccountByIdQuery query = new GetAccountByIdQuery(id);
        AccountResult result = getAccountByIdQueryHandler.handle(query);

        AccountResponse response = new AccountResponse(
                result.accountId(),
                result.clientId(),
                result.accountNumber(),
                result.accountType(),
                result.initialBalance(),
                result.currentBalance(),
                result.status()
        );
        return ResponseEntity.ok(response);
    }
    @GetMapping
    public ResponseEntity<AccountsResponse> getAllAccounts() {
        GetAllAccountsQuery query = new GetAllAccountsQuery();
        AccountsResult result = getAllAccountsQueryHandler.handle(query);

        List<AccountResponse> accounts = result.accounts().stream()
                .map(account -> new AccountResponse(
                        account.accountId(),
                        account.clientId(),
                        account.accountNumber(),
                        account.accountType(),
                        account.initialBalance(),
                        account.currentBalance(),
                        account.status()
                ))
                .toList();

        AccountsResponse response = new AccountsResponse(accounts);

        return ResponseEntity.ok(response);
    }
}