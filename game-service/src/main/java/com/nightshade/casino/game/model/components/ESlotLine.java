// Datei selbst erstellt (nach Vorlage)
package com.nightshade.casino.game.model.components;

import com.nightshade.casino.game.model.IGameStateModel;

/**
 * Defines the possible slot machine matching lines that create a payout.
 * 
 * @see IGameStateModel
 */
public enum ESlotLine {   
    HORIZONTAL,      
    VERTICAL,               
    DIAGONAL_UPPER_LEFT_TO_LOWER_RIGHT,
    DIAGONAL_UPPER_RIGHT_TO_LOWER_LEFT
}