// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.factory;

import java.math.BigDecimal;

import com.nightshade.casino.game.model.GameStateModel;
import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.model.components.CardRecord;
import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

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