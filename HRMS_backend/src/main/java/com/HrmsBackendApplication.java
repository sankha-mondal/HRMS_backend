package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HrmsBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(HrmsBackendApplication.class, args);
		System.out.println("HRMS application is running on Port No: 9090 ...");
	}
	
	/*
	 * Dependencies: Spring web, JPA, jdbc, MySQL, Devtools,   
	 * 	         pdfbox, jstl, servlet-api,  starter-mail
	 * This Contains HRMS backup code. Technology user: Spring Boot, MySQL. 
	 * HRMS Frontend source code: https://github.com/sankha-mondal/HRMS .
	 */

}
