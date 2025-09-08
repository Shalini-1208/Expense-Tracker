package com.expense.tracker.repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.expense.tracker.entity.Expense;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

	List<Expense> findByCategoryName(String categoryName);

	List<Expense> findByDate(Date date);

	List<Expense> findByCategoryNameAndDate(String categoryName, LocalDate date);

}
