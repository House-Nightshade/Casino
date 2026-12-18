// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.handler;

import java.math.BigDecimal;

import com.nightshade.casino.game.engine.IGameEngine;
import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.repository.IGameStateRepository;
import com.nightshade.casino.game.service.IUserService;
import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

public class GameHandler implements IGameHandler {

    public GameHandler(
        IGameEngine gameEngine,
        IGameStateRepository gameStateRepository,
        IUserService userService
    ) {

    }

    @Override
    public Result<IGameStateModel, IError> play(Long playerId, BigDecimal playerBet) {

        throw new UnsupportedOperationException("Unimplemented method 'play'");
    }

    @Override
    public Result<IGameStateModel, IError> getGame(Long id) {

        throw new UnsupportedOperationException("Unimplemented method 'getGame'");
    }

    @Override
    public Result<Iterable<IGameStateModel>, IError> getGames() {

        throw new UnsupportedOperationException("Unimplemented method 'getGames'");
    }

    @Override
    public Result<Iterable<IGameStateModel>, IError> getPlayerGames(Long id) {

        throw new UnsupportedOperationException("Unimplemented method 'getPlayerGames'");
    }
}