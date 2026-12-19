// Achtung: Datei übernommen aus der Vorlage aus Github und bereits angepasst
package com.nightshade.casino.game.handler;

import java.math.BigDecimal;

import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

/**
 * Defines the contract for coordinating the application operations
 * of slots.
 *
 * <p>
 * Implementations coordinate the game engine, repository and
 * external services to execute application operations.
 * </p>
 *
 * <p>
 * The handler is responsible for controlling application workflows
 * and propagating errors originating from the involved components
 * without exposing implementation-specific details to the controller.
 * </p>
 */
public interface IGameHandler {

    /**
     * Verifies the player, simulates a game and persists the result.
     *
     * @param playerId the positive player ID.
     * @param playerBet the positive amount wagered.
     * @return the persisted game model returned by the repository or an error.
     */
    Result<IGameStateModel, IError> play(Long playerId, BigDecimal playerBet);

    /**
     * Retrieves a persisted game by its ID.
     *
     * @param id the game ID.
     * @return the game model or an error.
     */
    Result<IGameStateModel, IError> getGame(Long id);

    /**
     * Retrieves all persisted games.
     *
     * @return the game models or an empty collection
     */
    Result<Iterable<IGameStateModel>, IError> getGames();

    /**
     * Verifies the existence of the specified player and retrieves
     * all persisted games associated with that player.
     *
     * @param id the positive player ID.
     * @return the player's game models or an empty collection
     *         if no games exist.
     */
    Result<Iterable<IGameStateModel>, IError> getPlayerGames(Long id);

    /**
     * Deletes a persisted game by its ID.
     *
     * @param id the game ID.
     * @return confirmation of the deletion or an error.
     */
    Result<Void, IError> deleteGame(Long id);
}