// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.model.components;

import com.nightshade.casino.game.model.IGameStateModel;

/**
 * Defines the possible poker hand evaluation results.
 * 
 * @see IGameStateModel
 */
public enum ESlotRank {
    ZERO_LINES,
    ONE_LINE_FRUITS,
    ONE_LINE_GEMS,
    ONE_LINE_SEVEN,
    TWO_LINES_FRUITS,
    TWO_LINES_GEMS,
    TWO_LINES_SEVEN,
    THREE_LINES_FRUITS,
    THREE_LINES_GEMS,
    THREE_LINES_SEVEN,
    FOUR_LINES_FRUITS,
    FOUR_LINES_GEMS,
    FOUR_LINES_SEVEN
}