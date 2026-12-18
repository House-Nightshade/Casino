// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.service.transaction;

import java.util.Objects;

import com.nightshade.casino.banking.utilities.transaction.EErrorCategory;
import com.nightshade.casino.banking.utilities.transaction.IError;

/**
 * Defines errors related to external service communication.
 * 
 * @see IUserService
 * @see EErrorCategory
 * @see IError
 */
public enum EServiceError implements IError {

    VERIFICATION_FAILED(EErrorCategory.INTERNAL_ERROR, "The user could not be verified.");
    
    private final EErrorCategory code;
    private final String message;

    EServiceError(EErrorCategory code, String message) {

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