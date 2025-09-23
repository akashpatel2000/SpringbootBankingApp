package com.example.demo.controller;
import com.example.demo.entity.*;
import com.example.demo.service.BankService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {
	
	@Autowired
	BankService service;
	
	@GetMapping ( value = "/accounts")
	public List<Account> getAccount() {
		
		return service.getAccounts();	
	}
	
	@GetMapping ( value = "/accounts/{id}")
	public Account getAccountbyId(@PathVariable("id") int id) {
		
		return service.getAccountsbyId(id);	
	}
	
	@PostMapping ( value = "/accounts/createAccount")
	public void createAccount(Account acc) {
		service.createAccount(acc);
	}
	
//	@PutMapping ( value = "/accounts/edit/id")
//	public ResponseBody editAccount(RequestBody Account acc) {
//		
//		
//		
//		return null;	
//	}
//	
	
}
