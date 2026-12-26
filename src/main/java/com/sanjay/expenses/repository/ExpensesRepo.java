package com.sanjay.expenses.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sanjay.expenses.model.Expenses;

@Repository
public interface ExpensesRepo extends JpaRepository<Expenses, Integer> {
	
}
