// Datei selbst erstellt (nach Vorlage)
package com.nightshade.casino.game.model.components;

import com.nightshade.casino.game.model.IGameStateModel;
import java.util.Objects;
import jakarta.persistence.Embeddable;

/**
 * Represents a slot symbol with its position.
 *
 * @param symbol the slot symbol.
 * @param position the position of the symbol.
 * 
 * @see IGameStateModel
 */
@Embeddable
public record SymbolRecord(ESlotSymbol symbol, ESlotPosition position) {

    /**
     * Creates a slot symbol with a position.
     *
     * @throws NullPointerException if either component is null.
     */
    public SymbolRecord {

        Objects.requireNonNull(symbol);
        Objects.requireNonNull(position);
    }

    /**
     * @return the slot symbol
     */
    public ESlotSymbol getSymbol() {
        return symbol;
    }

    /**
     * @return the position of the symbol
     */
    public ESlotPosition getPosition() {
        return position;
    }

    
}