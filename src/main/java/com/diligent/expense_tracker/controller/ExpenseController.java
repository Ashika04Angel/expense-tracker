package com.diligent.expense_tracker.controller;

import com.diligent.expense_tracker.model.Expense;
import com.diligent.expense_tracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // Add Expense
    @PostMapping
    public ResponseEntity<Expense> addExpense(@Valid @RequestBody Expense expense) {

        Expense savedExpense = expenseService.addExpense(expense);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedExpense);
    }

    // View All Expenses
    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses() {

        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    // Filter by Category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Expense>> getExpensesByCategory(
            @PathVariable String category) {

        return ResponseEntity.ok(expenseService.getExpensesByCategory(category));
    }

    // Total Expenses
    @GetMapping("/total")
    public ResponseEntity<Map<String, Double>> getTotalExpenses() {

        return ResponseEntity.ok(
                Map.of("total", expenseService.getTotalExpenses()));
    }

    // Total by Category
    @GetMapping("/total/{category}")
    public ResponseEntity<Map<String, Object>> getTotalByCategory(
            @PathVariable String category) {

        return ResponseEntity.ok(
                Map.of(
                        "category", category,
                        "total", expenseService.getTotalByCategory(category)
                ));
    }

    // Delete Expense
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id) {

        boolean deleted = expenseService.deleteExpense(id);

        if (deleted) {
            return ResponseEntity.ok("Expense deleted successfully.");
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Expense not found.");
    }
}