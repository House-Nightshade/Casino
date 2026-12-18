// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.handler.user;

import java.math.BigDecimal;

import com.nightshade.casino.banking.engine.user.IGameEngine;
import com.nightshade.casino.banking.model.user.IGameStateModel;
import com.nightshade.casino.banking.repository.user.IGameStateRepository;
import com.nightshade.casino.banking.service.user.IUserService;
import com.nightshade.casino.banking.utilities.user.IError;
import com.nightshade.casino.banking.utilities.user.Result;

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