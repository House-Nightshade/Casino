// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.factory.transaction;

import java.math.BigDecimal;

import com.nightshade.casino.banking.model.transaction.GameStateModel;
import com.nightshade.casino.banking.model.transaction.IGameStateModel;
import com.nightshade.casino.banking.model.transaction.components.CardRecord;
import com.nightshade.casino.banking.utilities.transaction.IError;
import com.nightshade.casino.banking.utilities.transaction.Result;

public class GameStateFactory implements IGameStateFactory {

    @Override
    public Result<IGameStateModel, IError> create(
        Long playerId,
        BigDecimal playerBet,
        Iterable<CardRecord> playerCards,
        BigDecimal payoutMultiplier
    ) {

        return GameStateModel.create(
            playerId,
            playerCards,
            playerBet,
            payoutMultiplier
        );
    }
}