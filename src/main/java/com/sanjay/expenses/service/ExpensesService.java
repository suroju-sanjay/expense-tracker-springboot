package com.sanjay.expenses.service;

import java.util.List;

import com.sanjay.expenses.model.Expenses;

//interface means what to do but not how to do...!
public interface ExpensesService {

	Expenses saveExpenses(Expenses e);

	Expenses getExpenses(Integer id);

	List<Expenses> getAllExpenses();

	void deleteExpenses(Integer id);



	Expenses updateExpenses(Expenses e);
}
