// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.service.transaction;

import com.nightshade.casino.banking.utilities.transaction.Result;
import com.nightshade.casino.banking.utilities.transaction.IError;

/**
 * Defines the contract for communication with the external User service.
 *
 * <p>
 * This interface abstracts the underlying communication mechanism
 * and allows application components to verify the existence of
 * users without depending on implementation-specific details
 * of the external service.
 * </p>
 */
public interface IUserService {
    
    /**
     * Checks whether a user exists.
     *
     * @param userId the positive user ID.
     * @return true if the user exists, false if not, or an error
     *         if verification fails.
     */
    Result<Boolean, IError> exists(Long userId);
}
