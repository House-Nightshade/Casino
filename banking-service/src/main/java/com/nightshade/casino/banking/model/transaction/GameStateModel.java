// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.model.transaction;

import java.math.BigDecimal;

import com.nightshade.casino.banking.model.transaction.components.CardRecord;
import com.nightshade.casino.banking.model.transaction.components.EHandRank;
import com.nightshade.casino.banking.utilities.transaction.IError;
import com.nightshade.casino.banking.utilities.transaction.Result;

public class GameStateModel implements IGameStateModel{

    private GameStateModel(
        Long playerId,
        Iterable<CardRecord> playerCards,
        BigDecimal playerBet,
        BigDecimal payoutMultiplier
    ){

    }

    //NOTE: A static factory method to create a valid instance of GameStateModel and ensure domain integrity.
    public static Result<GameStateModel, IError> create(
        Long playerId,
        Iterable<CardRecord> playerCards,
        BigDecimal playerBet,
        BigDecimal payoutMultiplier
    ){

        //TODO: Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getGameId'");
    }

    @Override
    public Long getGameId() {
        //TODO: Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getGameId'");
    }

    @Override
    public Long getPlayerId() {
        //TODO: Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPlayerId'");
    }

    @Override
    public Iterable<CardRecord> getPlayerCards() {
        //TODO: Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPlayerCards'");
    }

    @Override
    public EHandRank getHandRank() {
        //TODO: Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getHandRank'");
    }

    @Override
    public BigDecimal getPlayerBet() {
        //TODO: Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPlayerBet'");
    }

    @Override
    public BigDecimal getPlayerPayout() {
        //TODO: Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPlayerPayout'");
    }

    @Override
    public BigDecimal getPlayerNetProfit() {
        //TODO: Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPlayerNetProfit'");
    }

    @Override
    public BigDecimal getPayoutMultiplier() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPayoutMultiplier'");
    }
}