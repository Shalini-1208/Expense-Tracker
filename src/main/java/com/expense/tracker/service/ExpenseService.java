package com.expense.tracker.service;

import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.entity.User;
import com.expense.tracker.repository.ExpenseRepository;
import com.expense.tracker.repository.UserRepository;

@Service
public class ExpenseService {
	
	Logger logger = LoggerFactory.getLogger(ExpenseService.class);
	
	@Autowired
	private ExpenseRepository expenseRepository;
	
	@Autowired
	private UserRepository userRepository;

	public void addExpense(Expense expense) {
		
		User user = userRepository.findById(expense.getUser().getId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + expense.getUser().getId()));
		expense.setUser(user);
		List<Expense> existingExpenses = expenseRepository.findByCategoryNameAndDate(expense.getCategoryName(), expense.getDate());
		for(Expense existingExpense : existingExpenses) {
			if(existingExpense.getCategoryName().equals(expense.getCategoryName()) && 
               existingExpense.getDate().equals(expense.getDate()) &&
               existingExpense.getUser().getUserName().equals(expense.getUser().getUserName())) {
				
            	  existingExpense.setAmount(existingExpense.getAmount() + expense.getAmount());
            	  expenseRepository.save(existingExpense);
            	  return;
				
			}
		}
		Expense exp=expenseRepository.save(expense);
		if(exp==null) {
			logger.error("Error adding expense: {}", expense);
            throw new RuntimeException("Expense not added");
        }
		logger.info("Expense added successfully: {}", exp);
		
	}

	public List<Expense> getAllExpenses() {
		List<Expense> expenses = expenseRepository.findAll();
        if (expenses.isEmpty()) {
            logger.warn("No expenses found");
            return null;
        }
        logger.info("Retrieved {} expenses", expenses.size());
        return expenses;
	}

	public List<Expense> getExpensesByCategory(String categoryName) {
		List<Expense> expenses = expenseRepository.findByCategoryName(categoryName);
		if (expenses == null || expenses.isEmpty()) {
            logger.warn("No expenses found for category: {}", categoryName);
            return null;
        }
        logger.info("Retrieved {} expenses for category: {}", expenses.size(), categoryName);
        return expenses;
	}

	public List<Expense> getExpensesByDate(Date date) {
		List<Expense> expenses = expenseRepository.findByDate(date);
        if (expenses == null || expenses.isEmpty()) {
            logger.warn("No expenses found for date: {}", date);
            return null;
        }
        logger.info("Retrieved {} expenses for date: {}", expenses.size(), date);
        return expenses;
	}

}
