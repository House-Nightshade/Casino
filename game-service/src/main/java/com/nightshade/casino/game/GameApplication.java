// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The entry point of the Game application.
 */
@SpringBootApplication
public class GameApplication {

	/**
	 * Starts the Spring Boot application.
	 *
	 * @param args the command-line arguments.
	 */
	public static void main(String[] args) {
		
		SpringApplication.run(GameApplication.class, args);
	}

}