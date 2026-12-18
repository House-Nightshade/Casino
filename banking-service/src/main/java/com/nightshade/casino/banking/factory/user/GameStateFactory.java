// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.factory.user;

import java.math.BigDecimal;

import com.nightshade.casino.banking.model.user.GameStateModel;
import com.nightshade.casino.banking.model.user.IGameStateModel;
import com.nightshade.casino.banking.model.user.components.CardRecord;
import com.nightshade.casino.banking.utilities.user.IError;
import com.nightshade.casino.banking.utilities.user.Result;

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