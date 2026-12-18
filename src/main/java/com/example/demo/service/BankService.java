package com.example.demo.service;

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
		return repository.findById(id).orElse(null);
	}

	public void createAccount(Account acc) {
		repository.save(acc);
	}
	
	public boolean deposit(int id, int amount) {
		Account account = repository.findById(id).orElse(null);
		if (account == null) {
			return false;
		}
		account.setBalance(account.getBalance() + amount);
		repository.save(account);
		return true;
	}
	
	public boolean withdraw(int id, int amount) {
		Account account = repository.findById(id).orElse(null);
		if (account == null) {
			return false;
		}
		if (account.getBalance() < amount) {
			return false;
		}
		account.setBalance(account.getBalance() - amount);
		repository.save(account);
		return true;
	}
	
	public boolean deleteAccount(int id) {
		Account account = repository.findById(id).orElse(null);
		if (account == null) {
			return false;
		}
		repository.delete(account);
		return true;
	}

}
