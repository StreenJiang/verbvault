package com.example.atm.controller;

import com.example.atm.dto.*;
import com.example.atm.entity.Account;
import com.example.atm.service.AtmService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final AtmService atmService;

    public TransactionController(AtmService atmService) {
        this.atmService = atmService;
    }

    @PostMapping("/deposit")
    public ApiResponse<Account> deposit(@Valid @RequestBody DepositRequest request) {
        Account account = atmService.deposit(request.accountId(), request.amount());
        return ApiResponse.ok(account);
    }

    @PostMapping("/withdraw")
    public ApiResponse<Account> withdraw(@Valid @RequestBody DepositRequest request) {
        Account account = atmService.withdraw(request.accountId(), request.amount());
        return ApiResponse.ok(account);
    }

    @PostMapping("/transfer")
    public ApiResponse<List<Account>> transfer(@Valid @RequestBody TransferRequest request) {
        List<Account> accounts = atmService.transfer(request.fromAccountId(), request.toAccountId(), request.amount());
        return ApiResponse.ok(accounts);
    }
}
