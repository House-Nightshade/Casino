package com.nightshade.casino.game.model;

import java.math.BigDecimal;

import com.nightshade.casino.game.model.components.CardRecord;

record GameStateModelTestData(
    Long playerId,
    Iterable<CardRecord> playerCards,
    BigDecimal playerBet,
    BigDecimal payoutMultiplier
) {}