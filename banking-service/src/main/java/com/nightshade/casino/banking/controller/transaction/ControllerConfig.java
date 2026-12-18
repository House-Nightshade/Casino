// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.controller.transaction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ResourceLoader;

import com.nightshade.casino.banking.handler.transaction.IGameHandler;

@Configuration
public class ControllerConfig {

    @Bean
    public IGameController gameController(IGameHandler gameHandler, ResourceLoader resourceLoader) {

        return new GameController(gameHandler, resourceLoader);
    }
}