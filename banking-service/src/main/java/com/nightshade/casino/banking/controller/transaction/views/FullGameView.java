// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.controller.transaction.views;

import java.math.BigDecimal;
import java.util.Objects;

import com.nightshade.casino.banking.model.transaction.IGameStateModel;
import com.nightshade.casino.banking.model.transaction.components.CardRecord;
import com.nightshade.casino.banking.model.transaction.components.EHandRank;

/**
 * Represents a detailed view of a persisted game.
 *
 * @param gameId the game ID.
 * @param playerCards the dealt cards.
 * @param handRank the evaluated hand.
 * @param playerBet the amount wagered.
 * @param payoutMultiplier the payout multiplier.
 * @param playerPayout the gross payout.
 * @param playerNetProfit the net profit, which may be negative if the player lost money.
 */
public record FullGameView(
        Long gameId,
        Iterable<CardRecord> playerCards,
        EHandRank handRank,
        BigDecimal playerBet,
        BigDecimal payoutMultiplier,
        BigDecimal playerPayout,
        BigDecimal playerNetProfit
) {

    /**
     * Creates a game view.
     *
     * @throws NullPointerException if any component is null.
     */
    public FullGameView {

        Objects.requireNonNull(gameId);
        Objects.requireNonNull(playerCards);
        Objects.requireNonNull(handRank);
        Objects.requireNonNull(playerBet);
        Objects.requireNonNull(payoutMultiplier);
        Objects.requireNonNull(playerPayout);
        Objects.requireNonNull(playerNetProfit);
    }

    /**
     * Creates a detailed view of a persisted game.
     *
     * @param model the persisted game model.
     * @return the game view.
     * @throws NullPointerException if the model or a required property is null.
     */
    public static FullGameView of(IGameStateModel model) {

        Objects.requireNonNull(model);

        return new FullGameView(
                model.getGameId(),
                model.getPlayerCards(),
                model.getHandRank(),
                model.getPlayerBet(),
                model.getPayoutMultiplier(),
                model.getPlayerPayout(),
                model.getPlayerNetProfit()
        );
    }
}