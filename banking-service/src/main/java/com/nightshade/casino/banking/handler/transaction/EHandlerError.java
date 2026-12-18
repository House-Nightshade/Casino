package com.nightshade.casino.banking.handler.transaction;

import java.util.Objects;

import com.nightshade.casino.banking.utilities.transaction.EErrorCategory;
import com.nightshade.casino.banking.utilities.transaction.IError;

/**
 * Defines errors related to application workflows.
 * 
 * @see IGameHandler
 * @see EErrorCategory
 * @see IError
 */
public enum EHandlerError implements IError {

    ;
    
    private final EErrorCategory code;
    private final String message;

    EHandlerError(EErrorCategory code, String message) {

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
