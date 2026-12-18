package com.nightshade.casino.banking.model.transaction;

import java.math.BigDecimal;

import com.nightshade.casino.banking.model.transaction.components.CardRecord;

record GameStateModelTestData(
    Long playerId,
    Iterable<CardRecord> playerCards,
    BigDecimal playerBet,
    BigDecimal payoutMultiplier
) {}