package com.nightshade.casino.banking.factory.transaction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FactoryConfig {

    @Bean
    public IGameStateFactory gameStateFactory() {

        return new GameStateFactory();
    }
}