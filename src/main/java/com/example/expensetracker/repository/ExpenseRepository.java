package com.example.expensetracker.repository;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUser(User user);

    @Query("SELECT e FROM Expense e WHERE e.user = :user AND e.spentAt BETWEEN :from AND :to")
    List<Expense> findByUserAndDateRange(User user, LocalDateTime from, LocalDateTime to);

    @Query("SELECT NEW map(FUNCTION('date_trunc','month', e.spentAt) as month, SUM(e.amount) as total) FROM Expense e WHERE e.user = :user GROUP BY FUNCTION('date_trunc','month', e.spentAt)")
    List<Map<String, Object>> monthlyTotalsForUser(User user);
}
