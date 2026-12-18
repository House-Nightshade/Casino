// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.controller.transaction;

import java.util.Objects;

import com.nightshade.casino.banking.utilities.transaction.EErrorCategory;
import com.nightshade.casino.banking.utilities.transaction.IError;

/**
 * Defines errors related to request handling and response generation.
 * 
 * @see IGameController
 * @see EErrorCategory
 * @see IError
 */
public enum EControllerError implements IError {

    RULES_UNAVAILABLE(EErrorCategory.INTERNAL_ERROR, "The game rules could not be retrieved."),
    CHANCES_UNAVAILABLE(EErrorCategory.INTERNAL_ERROR, "The game probabilities could not be retrieved.");
    
    private final EErrorCategory code;
    private final String message;

    EControllerError(EErrorCategory code, String message) {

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