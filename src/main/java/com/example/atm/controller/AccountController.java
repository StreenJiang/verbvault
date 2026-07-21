package com.example.atm.controller;

import com.example.atm.dto.ApiResponse;
import com.example.atm.dto.CreateAccountRequest;
import com.example.atm.entity.Transaction;
import com.example.atm.entity.Account;
import com.example.atm.service.AtmService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AtmService atmService;

    public AccountController(AtmService atmService) {
        this.atmService = atmService;
    }

    @PostMapping
    public ApiResponse<Account> create(@Valid @RequestBody CreateAccountRequest request) {
        Account account = atmService.createAccount(request.name());
        return ApiResponse.ok(account);
    }

    @GetMapping("/{id}")
    public ApiResponse<Account> get(@PathVariable Long id) {
        Account account = atmService.getAccount(id);
        return ApiResponse.ok(account);
    }

    @GetMapping("/{id}/transactions")
    public ApiResponse<List<Transaction>> getHistory(@PathVariable Long id) {
        List<Transaction> transactions = atmService.getHistory(id);
        return ApiResponse.ok(transactions);
    }
}
