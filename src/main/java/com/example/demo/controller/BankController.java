package com.example.demo.controller;
import com.example.demo.entity.*;
import com.example.demo.service.BankService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BankController {
	
	@Autowired
	BankService service;
	
	@GetMapping ( value = "/accounts")
	public List<Account> getAccount() {
		
		return service.getAccounts();	
	}
	
	@GetMapping ( value = "/accounts/{id}")
	public ResponseEntity<Account> getAccountbyId(@PathVariable("id") int id) {
		
		Account account = service.getAccountsbyId(id);
		if (account == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(account);	
	}
	
	@PostMapping ( value = "/accounts/createAccount")
	public ResponseEntity<String> createAccount(@RequestBody Account acc) {
		if (acc.getAccountNumber() <= 0 || acc.getBalance() < 0) {
			return ResponseEntity.badRequest().body("Invalid account data");
		}
		service.createAccount(acc);
		return ResponseEntity.ok("Account created successfully");
	}
	
	@PutMapping("/accounts/deposit/{id}")
	public ResponseEntity<String> deposit(@PathVariable int id, @RequestParam int amount) {
		if (amount <= 0) {
			return ResponseEntity.badRequest().body("Deposit amount must be positive");
		}
		boolean success = service.deposit(id, amount);
		if (!success) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Deposit successful");
	}
	
	@PutMapping("/accounts/withdraw/{id}")
	public ResponseEntity<String> withdraw(@PathVariable int id, @RequestParam int amount) {
		if (amount <= 0) {
			return ResponseEntity.badRequest().body("Withdrawal amount must be positive");
		}
		boolean success = service.withdraw(id, amount);
		if (!success) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Withdrawal successful");
	}
	
	@PutMapping("/accounts/delete/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable int id) {
		boolean deleted = service.deleteAccount(id);
		if (!deleted) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Account deleted successfully");
	}
}
