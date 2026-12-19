// Datei selbst erstellt (nach Vorlage)
package com.nightshade.casino.game.model.components;

import com.nightshade.casino.game.model.IGameStateModel;

/**
 * Defines the possible slot symbols.
 * 
 * @see IGameStateModel
 */
public enum ESlotSymbol {
    CHERRY(ESlotSymbolCategory.FRUITS),
    LEMON(ESlotSymbolCategory.FRUITS),
    ORANGE(ESlotSymbolCategory.FRUITS),
    RUBY(ESlotSymbolCategory.GEMS),
    DIAMOND(ESlotSymbolCategory.GEMS),
    SEVEN(ESlotSymbolCategory.SEVEN);

    private final ESlotSymbolCategory category;

    ESlotSymbol(ESlotSymbolCategory category) {
        this.category = category;
    }

    public ESlotSymbolCategory getCategory() {
        return category;
    }
}