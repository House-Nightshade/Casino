// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.model.transaction.components;

import com.nightshade.casino.banking.model.transaction.IGameStateModel;
import java.util.Objects;
import jakarta.persistence.Embeddable;

/**
 * Represents a playing card.
 *
 * @param suit the card suit.
 * @param rank the card rank.
 * 
 * @see IGameStateModel
 */
@Embeddable
public record CardRecord(ECardSuit suit, ECardRank rank) {

    /**
     * Creates a playing card.
     *
     * @throws NullPointerException if either component is null.
     */
    public CardRecord {

        Objects.requireNonNull(suit);
        Objects.requireNonNull(rank);
    }
}