package com.nightshade.casino;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The entry point of the One-Hand Poker application.
 */
@SpringBootApplication
public class CasinoApplication {

	/**
	 * Starts the Spring Boot application.
	 *
	 * @param args the command-line arguments.
	 */
	public static void main(String[] args) {
		
		SpringApplication.run(CasinoApplication.class, args);
	}

}