// Datei übernommen aus der Vorlage aus Github und bereits angepasst
package com.nightshade.casino.game.model;

import java.math.BigDecimal;

import com.nightshade.casino.game.model.components.SymbolRecord;
import com.nightshade.casino.game.model.components.ESlotLine;
import com.nightshade.casino.game.model.components.ESlotRank;
import com.nightshade.casino.game.model.components.ESlotSymbolCategory;

/**
 * Defines the contract for representing the state of a completed
 * slot machine game.
 *
 * <p>
 * A game state model contains the player identifier, the player's
 * bet, the dealt symbols, the evaluated game result and the
 * corresponding payout information.
 * </p>
 *
 * <p>
 * A valid game state contains a positive player identifier,
 * a positive bet, exactly 9 symbols with distinct positions, a valid game result,
 * a non-negative payout multiplier and a non-negative payout.
 * </p>
 *
 * <p>
 * A newly constructed game state model does not have an assigned
 * game identifier until it is persisted. The public contract provides
 * read-only access to the completed game data.
 * </p>
 */
public interface IGameStateModel {


    /**
     * @return the game ID or null if the game has not been persisted.
     */
    Long getGameId();

    /**
     * @return the positive player ID.
     */
    Long getPlayerId();

    /**
     * @return an immutable collection of exactly 9
     *         non-null symbols with distinct positions dealt to the player.
     */
    Iterable<SymbolRecord> getPlayerSymbols();

    /**
     * @return the category of the symbol in the center of the middle row that the other  
     *         symbols have to match to create a line with payout.
     */
    ESlotSymbolCategory getCenterSymbolCategory();

    /**
     * @return the matching slot line(s).
     */
    Iterable<ESlotLine> getMatchingLines();

    /**
     * @return the evaluated game result.
     */
    ESlotRank getSlotRank();

    /**
     * @return the positive amount wagered.
     */
    BigDecimal getPlayerBet();

    /**
     * @return the non-negative payout multiplier.
     */
    BigDecimal getPayoutMultiplier();
    
    /**
     * @return the non-negative gross payout calculated by
     *         multiplying the player bet by the payout multiplier.
     */
    BigDecimal getPlayerPayout();

    /**
     * @return the signed net profit calculated by subtracting
     *         the player bet from the gross payout.
     */
    BigDecimal getPlayerNetProfit();
}