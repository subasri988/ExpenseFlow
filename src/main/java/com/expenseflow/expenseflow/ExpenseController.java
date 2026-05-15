package com.expenseflow.expenseflow;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ExpenseController {

    List<Expense> expenses = new ArrayList<>();

    // Add expense
    @PostMapping("/add")
    public String addExpense(@RequestBody Expense e) {
        expenses.add(e);
        return "Expense added successfully!";
    }

    // Get all expenses
    @GetMapping("/all")
    public List<Expense> getAll() {
        return expenses;
    }

    // Get total spending
    @GetMapping("/total")
    public double getTotal() {
        double sum = 0;
        for (Expense e : expenses) {
            sum += e.amount;
        }
        return sum;
    }

    // Clear all expenses (optional but useful)
    @DeleteMapping("/clear")
    public String clearAll() {
        expenses.clear();
        return "All expenses cleared!";
    }
}