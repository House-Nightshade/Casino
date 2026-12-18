// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.factory.transaction;

import java.util.Objects;

import com.nightshade.casino.banking.utilities.transaction.EErrorCategory;
import com.nightshade.casino.banking.utilities.transaction.IError;

/**
 * Defines errors related to game model construction.
 * 
 * @see IGameStateFactory
 * @see EErrorCategory
 * @see IError
 */
public enum EFactoryError implements IError {

    ;
    
    private final EErrorCategory code;
    private final String message;

    EFactoryError(EErrorCategory code, String message) {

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