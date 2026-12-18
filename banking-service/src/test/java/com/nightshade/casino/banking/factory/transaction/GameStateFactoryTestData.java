package com.nightshade.casino.banking.factory.transaction;

import java.math.BigDecimal;

import com.nightshade.casino.banking.model.transaction.components.CardRecord;

record GameStateFactoryTestData(
    Long playerId,
    Iterable<CardRecord> playerCards,
    BigDecimal playerBet,
    BigDecimal payoutMultiplier
) {}
