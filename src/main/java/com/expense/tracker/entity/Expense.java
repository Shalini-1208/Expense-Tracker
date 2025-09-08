package com.expense.tracker.entity;

import java.time.LocalDate;


import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Expense {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    private String description;
    @Min(value = 1, message = "Amount must be greater than or equal to 1")
    private Double amount;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    @NotBlank(message = "Category name cannot be blank")
    private String categoryName;
    @ManyToOne
    private User user;
    
    
	public Expense() {
	
	}
	public Expense(Long id, String description, Double amount, LocalDate date, String categoryName) {
		super();
		this.id = id;
		this.description = description;
		this.amount = amount;
		this.date = date;
		this.categoryName = categoryName;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	@Override
	public String toString() {
		return "Expense [id=" + id + ", description=" + description + ", amount=" + amount + ", date=" + date
				+ ", categoryName=" + categoryName + "]";
	}
    
    

}
