package com.diligent.expense_tracker.service;

import com.diligent.expense_tracker.model.Expense;
import com.diligent.expense_tracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

	private final ExpenseRepository repository;

	public ExpenseService(ExpenseRepository repository) {
	    this.repository = repository;
	}

    // Add Expense
    public Expense addExpense(Expense expense) {
        expense.setId(repository.getNextId());
        repository.getAllExpenses().add(expense);
        return expense;
    }

    // Get All Expenses
    public List<Expense> getAllExpenses() {
        return repository.getAllExpenses();
    }

    // Filter by Category
    public List<Expense> getExpensesByCategory(String category) {
        return repository.getAllExpenses()
                .stream()
                .filter(expense ->
                        expense.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Calculate Total Expenses
    public double getTotalExpenses() {
        return repository.getAllExpenses()
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Calculate Total by Category
    public double getTotalByCategory(String category) {
        return repository.getAllExpenses()
                .stream()
                .filter(expense ->
                        expense.getCategory().equalsIgnoreCase(category))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Delete Expense
    public boolean deleteExpense(Long id) {
        return repository.getAllExpenses()
                .removeIf(expense -> expense.getId().equals(id));
    }
}