// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.engine;

import java.math.BigDecimal;

import com.nightshade.casino.game.factory.IGameStateFactory;
import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

public class GameEngine implements IGameEngine {

    public GameEngine(IGameStateFactory gameStateFactory) {

    }

    @Override
    public Result<IGameStateModel, IError> play(Long playerId, BigDecimal playerBet) {

        throw new UnsupportedOperationException("Unimplemented method 'play'");
    }
}