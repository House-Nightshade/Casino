// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.model.transaction.components;

import com.nightshade.casino.banking.model.transaction.IGameStateModel;

/**
 * Defines the possible poker hand evaluation results.
 * 
 * @see IGameStateModel
 */
public enum EHandRank {
    ROYAL_FLUSH,
    STRAIGHT_FLUSH,
    FOUR_OF_A_KIND,
    FULL_HOUSE,
    FLUSH,
    STRAIGHT,
    THREE_OF_A_KIND,
    TWO_PAIR,
    JACKS_OR_BETTER,
    LOW_PAIR,
    HIGH_CARD
}