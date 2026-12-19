// Achtung: Datei übernommen aus der Vorlage aus Github und bereits angepasst
package com.nightshade.casino.game.handler;

import java.math.BigDecimal;

import com.nightshade.casino.game.engine.IGameEngine;
import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.repository.IGameStateRepository;
import com.nightshade.casino.game.service.IUserService;
import com.nightshade.casino.game.utilities.ErrorResult;
import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

public class GameHandler implements IGameHandler {

    private final IGameEngine gameEngine;
    private final IGameStateRepository gameStateRepository;
    private final IUserService userService;

    public GameHandler(
        IGameEngine gameEngine,
        IGameStateRepository gameStateRepository,
        IUserService userService
    ) {

        this.gameEngine = gameEngine;
        this.gameStateRepository = gameStateRepository;
        this.userService = userService;
    }

    @Override
    public Result<IGameStateModel, IError> play(Long playerId, BigDecimal playerBet) {

        var playerError = verifyPlayer(playerId);

        if (playerError.isFailure()) {

            return Result.failure(playerError);
        }

        var playedGame = gameEngine.play(playerId, playerBet);

        if (playedGame.isFailure()) {

            return Result.failure(playedGame);
        }

        return gameStateRepository.save(playedGame.getSuccessData());
    }

    @Override
    public Result<IGameStateModel, IError> getGame(Long id) {

        return gameStateRepository.findById(id);
    }

    @Override
    public Result<Iterable<IGameStateModel>, IError> getGames() {

        return gameStateRepository.findAll();
    }

    @Override
    public Result<Iterable<IGameStateModel>, IError> getPlayerGames(Long id) {

        var playerError = verifyPlayer(id);

        if (playerError.isFailure()) {

            return Result.failure(playerError);
        }

        return gameStateRepository.findAllByPlayerId(id);
    }

    @Override
    public Result<Void, IError> deleteGame(Long id) {
        return gameStateRepository.deleteById(id);
    }

    private ErrorResult<IError> verifyPlayer(Long playerId) {

        var player = userService.exists(playerId);

        if (player.isFailure()) {

            return ErrorResult.failure(player.getFailureData());
        }

        if (!player.getSuccessData()) {

            return ErrorResult.failure(EHandlerError.PLAYER_NOT_FOUND);
        }

        return ErrorResult.success();
    }
}