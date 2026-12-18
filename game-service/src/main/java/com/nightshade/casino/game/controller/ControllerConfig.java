// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.controller;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ResourceLoader;

import com.nightshade.casino.game.handler.IGameHandler;

@Configuration
public class ControllerConfig {

    @Bean
    public IGameController gameController(IGameHandler gameHandler, ResourceLoader resourceLoader) {

        return new GameController(gameHandler, resourceLoader);
    }
}