// Achtung: Datei übernommen aus der Vorlage aus Github und bereits angepasst
package com.nightshade.casino.game.repository;

import java.util.Objects;

import com.nightshade.casino.game.utilities.EErrorCategory;
import com.nightshade.casino.game.utilities.IError;

/**
 * Defines errors related to game persistence and retrieval.
 * 
 * @see IGameStateRepository
 * @see EErrorCategory
 * @see IError
 */
public enum ERepositoryError implements IError {

    GAME_NOT_FOUND(EErrorCategory.NOT_FOUND, "No game exists for the specified game ID."),
    PERSISTENCE_FAILED(EErrorCategory.INTERNAL_ERROR, "The game could not be persisted."),
    RETRIEVAL_FAILED(EErrorCategory.INTERNAL_ERROR, "The persisted games could not be retrieved."),
    DELETE_FAILED(EErrorCategory.INTERNAL_ERROR, "The game could not be deleted.");
    
    private final EErrorCategory code;
    private final String message;

    ERepositoryError(EErrorCategory code, String message) {

        this.code = Objects.requireNonNull(code);
        this.message = Objects.requireNonNull(message);
    }

    @Override
    public EErrorCategory getCategory() {

        return code;
    }

    @Override
    public String getMessage() {

        return message;
    }
}