package com.nightshade.casino.banking.model.user;

import java.math.BigDecimal;

import com.nightshade.casino.banking.model.user.components.CardRecord;

record GameStateModelTestData(
    Long playerId,
    Iterable<CardRecord> playerCards,
    BigDecimal playerBet,
    BigDecimal payoutMultiplier
) {}