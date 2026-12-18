// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.engine;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nightshade.casino.game.factory.IGameStateFactory;

@Configuration
public class EngineConfig {

    @Bean
    public IGameEngine gameEngine(IGameStateFactory gameStateFactory) {

        return new GameEngine(gameStateFactory);
    }
}