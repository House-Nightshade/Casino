// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.model.transaction;

import java.util.Objects;

import com.nightshade.casino.banking.utilities.transaction.EErrorCategory;
import com.nightshade.casino.banking.utilities.transaction.IError;

/**
 * Defines errors related to invalid game model data.
 * 
 * @see IGameStateModel
 * @see EErrorCategory
 * @see IError
 */
public enum EModelError implements IError {

    INVALID_PLAYER_ID(EErrorCategory.INVALID_INPUT, "The player ID must not be null and must be greater than zero."),
    INVALID_PLAYER_CARDS(EErrorCategory.INVALID_INPUT, "The player card array must not be null or contain null elements."),
    INVALID_PLAYER_BET(EErrorCategory.INVALID_INPUT, "The player bet must not be null, must be greater than zero, and must have at most two decimal places."),
    INVALID_PAYOUT_MULTIPLIER(EErrorCategory.INVALID_INPUT, "The payout multiplier must not be null, must be greater than or equal to zero, and must have at most one decimal place.");
    
    private final EErrorCategory category;
    private final String message;

    EModelError(EErrorCategory category, String message) {

        this.category = Objects.requireNonNull(category);
        this.message = Objects.requireNonNull(message);
    }

    @Override
    public EErrorCategory getCategory() {

        return category;
    }

    @Override
    public String getMessage() {

        return message;
    }
}