package com.expense.tracker.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.service.ExpenseService;

@RestController
@RequestMapping("/expense_tracker")
public class ExpenceController {
	
	@Autowired
	private ExpenseService expenseService;
	
	@PostMapping("/user_expense")
	public String addExpense(@RequestBody Expense expense) {
		expenseService.addExpense(expense);
		return "Expense added successfully";
		
	}
	
	@GetMapping("/user_expenses")
	public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
        
    }
	
	@GetMapping("/expenseByCategory/{categoryName}")
	public List<Expense> getExpensesByCategory(@PathVariable String categoryName) {
        List<Expense> expenses = expenseService.getExpensesByCategory(categoryName);
        if (expenses == null || expenses.isEmpty()) {
            return null;
        }
        return expenses;
    }
	
	@GetMapping("/expenseByDate")
	public List<Expense> getExpensesByDate(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd")Date date) {
        List<Expense> expenses = expenseService.getExpensesByDate(date);
        if (expenses == null || expenses.isEmpty()) {
            return null;
        }
        return expenses;
	}
	
	
	
        
	

}
