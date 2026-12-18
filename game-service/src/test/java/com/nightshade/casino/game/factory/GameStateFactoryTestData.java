package com.nightshade.casino.game.factory;

import java.math.BigDecimal;

import com.nightshade.casino.game.model.components.CardRecord;

record GameStateFactoryTestData(
    Long playerId,
    Iterable<CardRecord> playerCards,
    BigDecimal playerBet,
    BigDecimal payoutMultiplier
) {}
