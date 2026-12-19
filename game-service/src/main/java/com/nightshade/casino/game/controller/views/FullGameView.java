// Datei übernommen aus der Vorlage aus Github und bereits angepasst
package com.nightshade.casino.game.controller.views;

import java.math.BigDecimal;
import java.util.Objects;

import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.model.components.ESlotLine;
import com.nightshade.casino.game.model.components.ESlotRank;
import com.nightshade.casino.game.model.components.ESlotSymbolCategory;
import com.nightshade.casino.game.model.components.SymbolRecord;

/**
 * Represents a detailed view of a persisted game.
 *
 * @param gameId the game ID.
 * @param playerSymbols the dealt symbols.
 * @param matchingLines the position of the payout lines with matching symbols.
 * @param centerSymbolCategory the category of symbol in the center that others have to match to create a line with payout.
 * @param slotRank the evaluated slot result.
 * @param playerBet the amount wagered.
 * @param payoutMultiplier the payout multiplier.
 * @param playerPayout the gross payout.
 * @param playerNetProfit the net profit, which may be negative if the player lost money.
 */
public record FullGameView(
        Long gameId,
        Iterable<SymbolRecord> playerSymbols,
        Iterable<ESlotLine> matchingLines,
        ESlotSymbolCategory centerSymbolCategory,
        ESlotRank slotRank,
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
        Objects.requireNonNull(playerSymbols);
        Objects.requireNonNull(matchingLines);
        Objects.requireNonNull(centerSymbolCategory);
        Objects.requireNonNull(slotRank);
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
                model.getPlayerSymbols(),
                model.getMatchingLines(),
                model.getCenterSymbolCategory(),
                model.getSlotRank(),
                model.getPlayerBet(),
                model.getPayoutMultiplier(),
                model.getPlayerPayout(),
                model.getPlayerNetProfit()
        );
    }
}