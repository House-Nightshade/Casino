package com.nightshade.casino.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The entry point of the Banking application.
 */
@SpringBootApplication
public class BankingApplication {

	/**
	 * Starts the Spring Boot application.
	 *
	 * @param args the command-line arguments.
	 */
	public static void main(String[] args) {
		
		SpringApplication.run(BankingApplication.class, args);
	}

}