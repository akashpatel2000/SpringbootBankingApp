package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.demo.entity.*;

@SpringBootApplication
public class MyNewApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(MyNewApplication.class, args);
		
		System.out.println("HelloWorld");
		
		Person person = context.getBean(Person.class);
		
		person.printPerson(); 

	}

}
