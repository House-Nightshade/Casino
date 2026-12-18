package com.nightshade.casino.banking.factory.user;

import java.math.BigDecimal;

import com.nightshade.casino.banking.model.user.components.CardRecord;

record GameStateFactoryTestData(
    Long playerId,
    Iterable<CardRecord> playerCards,
    BigDecimal playerBet,
    BigDecimal payoutMultiplier
) {}
