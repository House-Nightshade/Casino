// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.engine;

import java.math.BigDecimal;

import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.utilities.Result;
import com.nightshade.casino.game.utilities.IError;

/**
 * Defines the contract for executing the game mechanics of One-Hand Poker.
 *
 * <p>
 * Implementations are responsible for generating the player's hand,
 * evaluating the hand rank and determining the corresponding
 * payout multiplier according to the game rules.
 * </p>
 *
 * <p>
 * The engine delegates the construction of the completed game state
 * model to the game state factory and does not perform persistence
 * or communication with external services.
 * </p>
 */
public interface IGameEngine {
    
    /**
     * Simulates a complete game without persisting it.
     *
     * @param playerId the positive player ID.
     * @param playerBet the positive amount wagered.
     * @return the completed game model or an error.
     */
    Result<IGameStateModel, IError> play(Long playerId, BigDecimal playerBet);
}