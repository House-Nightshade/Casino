// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.handler.transaction;

import java.math.BigDecimal;

import com.nightshade.casino.banking.engine.transaction.IGameEngine;
import com.nightshade.casino.banking.model.transaction.IGameStateModel;
import com.nightshade.casino.banking.repository.transaction.IGameStateRepository;
import com.nightshade.casino.banking.service.transaction.IUserService;
import com.nightshade.casino.banking.utilities.transaction.IError;
import com.nightshade.casino.banking.utilities.transaction.Result;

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