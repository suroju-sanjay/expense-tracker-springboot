package com.sanjay.expenses.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanjay.expenses.model.Expenses;
import com.sanjay.expenses.service.ExpensesService;

@RestController
@RequestMapping("/expenses")
public class ExpensesController {

	@Autowired
	ExpensesService ExpensesService;

//http:localhost:9912/Expenses/createexpenses
	@PostMapping("/createexpenses")
	Expenses createExpenses(@RequestBody Expenses e) {
		return ExpensesService.saveExpenses(e);
	}

	// http://localhost:9912/Expenses/getexpenses/1
	@GetMapping("getexpenses/{eid}")
	Expenses getExpenses(@PathVariable Integer eid) {
		return ExpensesService.getExpenses(eid);

	}

	// http://localhost:9912/Expenses/deleteexpenses/1
	@DeleteMapping("deleteexpenses/{eid}")
	String deletestudent(@PathVariable Integer eid) {
		ExpensesService.deleteExpenses(eid);
		return "deleted expenses with" + eid + "successfully";
	}
//http://localhost:9912/expenses/updateexpenses/3
	@PutMapping("updateexpenses/{eid}")
	Expenses updateExpenses(@PathVariable Integer eid,
			@RequestBody Expenses e) {
		Expenses ExpensesFromDb =ExpensesService.getExpenses(eid);
		ExpensesFromDb.setTitle(e.getTitle());
		ExpensesFromDb.setAmount(e.getAmount());
		ExpensesFromDb.setCategory(e.getCategory());
		ExpensesFromDb.setDate(e.getDate());
		ExpensesFromDb.setDescription(e.getDescription());

		return ExpensesService.updateExpenses(ExpensesFromDb);

	}

}
