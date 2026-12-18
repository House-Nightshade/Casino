package com.nightshade.casino.repository;

import java.util.Objects;

import com.nightshade.casino.utilities.EErrorCategory;
import com.nightshade.casino.utilities.IError;

/**
 * Defines errors related to game persistence and retrieval.
 * 
 * @see IGameStateRepository
 * @see EErrorCategory
 * @see IError
 */
public enum ERepositoryError implements IError {

    ;
    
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
