// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.engine;

import java.util.Objects;

import com.nightshade.casino.game.utilities.EErrorCategory;
import com.nightshade.casino.game.utilities.IError;

/**
 * Defines errors related to game simulation.
 * 
 * @see IGameEngine
 * @see EErrorCategory
 * @see IError
 */
public enum EEngineError implements IError {

    ;
    
    private final EErrorCategory code;
    private final String message;

    EEngineError(EErrorCategory code, String message) {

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
