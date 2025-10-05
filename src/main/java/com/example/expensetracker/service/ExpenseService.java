package com.example.expensetracker.service;

import com.example.expensetracker.model.Category;
import com.example.expensetracker.model.Expense;
import com.example.expensetracker.model.User;
import com.example.expensetracker.repository.CategoryRepository;
import com.example.expensetracker.repository.ExpenseRepository;
import com.example.expensetracker.repository.UserRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository er, UserRepository ur, CategoryRepository cr) {
        this.expenseRepository = er;
        this.userRepository = ur;
        this.categoryRepository = cr;
    }

    public Expense addExpense(Expense expense, String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        expense.setUser(user);
        if (expense.getSpentAt() == null) expense.setSpentAt(LocalDateTime.now());
        if (expense.getCategory() != null && expense.getCategory().getId() != null) {
            Category cat = categoryRepository.findById(expense.getCategory().getId()).orElse(null);
            expense.setCategory(cat);
        }
        return expenseRepository.save(expense);
    }

    public List<Expense> listExpenses(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return expenseRepository.findByUser(user);
    }

    public Optional<Expense> getExpense(Long id) {
        return expenseRepository.findById(id);
    }

    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    @Cacheable("monthlyTotals")
    public List<?> monthlyTotals(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return expenseRepository.monthlyTotalsForUser(user);
    }
}
