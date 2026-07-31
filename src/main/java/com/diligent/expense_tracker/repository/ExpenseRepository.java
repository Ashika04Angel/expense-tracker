package com.diligent.expense_tracker.repository;

import com.diligent.expense_tracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ExpenseRepository {

    private final List<Expense> expenses = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    // Generate the next ID
    public Long getNextId() {
        return idCounter.getAndIncrement();
    }

    // Return all expenses
    public List<Expense> getAllExpenses() {
        return expenses;
    }
}