package com.example.demo.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Account;
import com.example.demo.repository.BankRepository;

@Service
public class BankService {
	
	@Autowired
	BankRepository repository;
	
	public List<Account> getAccounts(){
		return repository.findAll();		
	}

	public Account getAccountsbyId(int id) {
		// TODO Auto-generated method stub
				
		return repository.findById(id).orElse(new Account());
		
	}

	public void createAccount(Account acc) {
		// TODO Auto-generated method stub
		
		repository.save(acc);
		
	}

}
