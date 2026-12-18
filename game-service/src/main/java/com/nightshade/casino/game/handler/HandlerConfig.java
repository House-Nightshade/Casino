// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.handler;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nightshade.casino.game.engine.IGameEngine;
import com.nightshade.casino.game.repository.IGameStateRepository;
import com.nightshade.casino.game.service.IUserService;

@Configuration
public class HandlerConfig {

    @Bean
    public IGameHandler gameHandler(
        IGameEngine gameEngine,
        IGameStateRepository gameStateRepository,
        IUserService userService
    ) {

        return new GameHandler(gameEngine, gameStateRepository, userService);
    }
}