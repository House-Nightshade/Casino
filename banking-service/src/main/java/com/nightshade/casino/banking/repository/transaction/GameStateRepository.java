// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.repository.transaction;

import com.nightshade.casino.banking.model.transaction.IGameStateModel;
import com.nightshade.casino.banking.utilities.transaction.IError;
import com.nightshade.casino.banking.utilities.transaction.Result;

public class GameStateRepository implements IGameStateRepository {

    public GameStateRepository(IGameStateJPARepository jpaRepository) {

    }

    @Override
    public Result<IGameStateModel, IError> save(IGameStateModel model) {

        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }

    @Override
    public Result<IGameStateModel, IError> findById(Long id) {

        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public Result<Iterable<IGameStateModel>, IError> findAll() {

        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public Result<Iterable<IGameStateModel>, IError> findAllByPlayerId(Long playerId) {

        throw new UnsupportedOperationException("Unimplemented method 'findAllByPlayerId'");
    }
}