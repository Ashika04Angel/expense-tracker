package com.diligent.expense_tracker;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.diligent.expense_tracker.model.Expense;
import com.diligent.expense_tracker.repository.ExpenseRepository;
import com.diligent.expense_tracker.service.ExpenseService;

class ExpenseServiceTest {

    private ExpenseService expenseService;

    @BeforeEach
    void setUp() {
        ExpenseRepository repository = new ExpenseRepository();
        expenseService = new ExpenseService(repository);
    }

    @Test
    void testAddExpense() {

        Expense expense = new Expense(
                null,
                "Lunch",
                250,
                "Food",
                LocalDate.now());

        Expense saved = expenseService.addExpense(expense);

        assertNotNull(saved.getId());
        assertEquals("Lunch", saved.getTitle());
    }

    @Test
    void testGetAllExpenses() {

        expenseService.addExpense(
                new Expense(null, "Lunch", 200, "Food", LocalDate.now()));

        List<Expense> expenses = expenseService.getAllExpenses();

        assertEquals(1, expenses.size());
    }

    @Test
    void testFilterByCategory() {

        expenseService.addExpense(
                new Expense(null, "Lunch", 200, "Food", LocalDate.now()));

        expenseService.addExpense(
                new Expense(null, "Bus", 100, "Travel", LocalDate.now()));

        List<Expense> foodExpenses =
                expenseService.getExpensesByCategory("Food");

        assertEquals(1, foodExpenses.size());
        assertEquals("Food", foodExpenses.get(0).getCategory());
    }

    @Test
    void testTotalExpenses() {

        expenseService.addExpense(
                new Expense(null, "Lunch", 200, "Food", LocalDate.now()));

        expenseService.addExpense(
                new Expense(null, "Bus", 300, "Travel", LocalDate.now()));

        assertEquals(500, expenseService.getTotalExpenses());
    }

    @Test
    void testDeleteExpense() {

        Expense expense = expenseService.addExpense(
                new Expense(null, "Lunch", 200, "Food", LocalDate.now()));

        boolean deleted =
                expenseService.deleteExpense(expense.getId());

        assertTrue(deleted);
    }
}