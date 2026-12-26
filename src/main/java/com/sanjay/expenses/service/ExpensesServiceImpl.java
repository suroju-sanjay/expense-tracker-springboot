package com.sanjay.expenses.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjay.expenses.model.Expenses;
import com.sanjay.expenses.repository.ExpensesRepo;
//a class is helping how to do what we declared un interface
@Service
public class ExpensesServiceImpl implements ExpensesService{
	@Autowired
	ExpensesRepo expensesRepo;
	
	@Override
	public Expenses saveExpenses(Expenses e) {
		
		return expensesRepo.save(e);
	}

	@Override
	public Expenses getExpenses(Integer id) {
		
		return expensesRepo.findById(id).orElseThrow();
	}

	@Override
	public List<Expenses> getAllExpenses() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteExpenses(Integer id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Expenses updateExpenses(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
