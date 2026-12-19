// Achtung: Datei übernommen aus der Vorlage aus Github und bereits angepasst
package com.nightshade.casino.game.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.nightshade.casino.game.model.GameStateModel;
import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

public class GameStateRepository implements IGameStateRepository {

    private final IGameStateJPARepository jpaRepository;

    public GameStateRepository(IGameStateJPARepository jpaRepository) {

        this.jpaRepository = jpaRepository;
    }

    @Override
    public Result<IGameStateModel, IError> save(IGameStateModel model) {

        try {

            return Result.success(jpaRepository.save((GameStateModel) model));
        }
        catch (DataAccessException exception) {

            return Result.failure(ERepositoryError.PERSISTENCE_FAILED);
        }
    }

    @Override
    public Result<IGameStateModel, IError> findById(Long id) {

        try {

            return jpaRepository.findById(id)
                .map(Result::<IGameStateModel, IError>success)
                .orElseGet(() -> Result.failure(ERepositoryError.GAME_NOT_FOUND));
        }
        catch (DataAccessException exception) {

            return Result.failure(ERepositoryError.RETRIEVAL_FAILED);
        }
    }

    @Override
    public Result<Void, IError> deleteById(Long id) {

        try {

            if (!jpaRepository.existsById(id)) {

                return Result.failure(ERepositoryError.GAME_NOT_FOUND);
            }

            jpaRepository.deleteById(id);

            return Result.success(null);
        }
        catch (DataAccessException exception) {

            return Result.failure(ERepositoryError.DELETE_FAILED);
        }
    }

    @Override
    public Result<Iterable<IGameStateModel>, IError> findAll() {

        try {

            return Result.success(List.copyOf(jpaRepository.findAll()));
        }
        catch (DataAccessException exception) {

            return Result.failure(ERepositoryError.RETRIEVAL_FAILED);
        }
    }

    @Override
    public Result<Iterable<IGameStateModel>, IError> findAllByPlayerId(Long playerId) {

        try {

            List<IGameStateModel> games = new ArrayList<>();

            for (GameStateModel game : jpaRepository.findAll()) {

                if (playerId.equals(game.getPlayerId())) {

                    games.add(game);
                }
            }

            return Result.success(List.copyOf(games));
        }
        catch (DataAccessException exception) {

            return Result.failure(ERepositoryError.RETRIEVAL_FAILED);
        }
    }
}