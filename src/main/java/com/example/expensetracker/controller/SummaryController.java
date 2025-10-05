package com.example.expensetracker.controller;

import com.example.expensetracker.service.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/summary")
public class SummaryController {
    private final ExpenseService expenseService;

    public SummaryController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping("/monthly")
    public ResponseEntity<?> monthly(Authentication auth) {
        String username = auth.getName();
        return ResponseEntity.ok(expenseService.monthlyTotals(username));
    }
}
