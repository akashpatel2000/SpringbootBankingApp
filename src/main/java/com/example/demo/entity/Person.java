package com.example.demo.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person {

	private String name;
	private Account account;
	private String address;
	private int phone;
	private String email;
	
	public Person() {}
	
	@Autowired
	public Person(Account account) {
        this.account = account;
    }
	
	public Person(String name, Account account, String address, int phone, String email) {
		this.name = name;
		this.account = account;
		this.address = address;
		this.phone = phone;
		this.email = email;
	}
	
	public void printPerson() {
		account.printAccount();
	}

	public String getName() {
		return name;
	}

	public Account getAccount() {
		return account;
	}

	public String getAddress() {
		return address;
	}

	public int getPhone() {
		return phone;
	}

	public String getEmail() {
		return email;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setPhone(int phone) {
		this.phone = phone;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
}
