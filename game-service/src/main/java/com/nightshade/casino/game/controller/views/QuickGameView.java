// Datei übernommen aus der Vorlage aus Github und bereits angepasst

package com.nightshade.casino.game.controller.views;

import java.math.BigDecimal;
import java.util.Objects;

import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.model.components.SymbolRecord;

/**
 * Represents a simplified view of a persisted game.
 *
 * @param gameId the game ID.
 * @param playerSymbols the dealt symbols.
 * @param playerBet the amount wagered.
 * @param playerPayout the gross payout.
 */
public record QuickGameView(
        Long gameId,
        Iterable<SymbolRecord> playerSymbols,
        BigDecimal playerBet,
        BigDecimal playerPayout
) {

    /**
     * Creates a game view.
     *
     * @throws NullPointerException if any component is null.
     */
    public QuickGameView {

        Objects.requireNonNull(gameId);
        Objects.requireNonNull(playerSymbols);
        Objects.requireNonNull(playerBet);
        Objects.requireNonNull(playerPayout);
    }

    /**
     * Creates a simplified view of a persisted game.
     *
     * @param model the persisted game model.
     * @return the game view.
     * @throws NullPointerException if the model or a required property is null.
     */
    public static QuickGameView of(IGameStateModel model) {

        Objects.requireNonNull(model);

        return new QuickGameView(
                model.getGameId(),
                model.getPlayerSymbols(),
                model.getPlayerBet(),
                model.getPlayerPayout()
        );
    }
}