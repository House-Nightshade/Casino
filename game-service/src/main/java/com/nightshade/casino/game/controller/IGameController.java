// Achtung: Datei übernommen aus der Vorlage aus Github und bereits angepasst
package com.nightshade.casino.game.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import com.nightshade.casino.game.controller.requests.PlayRequest;

/**
 * Defines the REST API contract for the slots application.
 *
 * <p>
 * This interface exposes endpoints for playing games, retrieving game
 * information, retrieving statistical information and accessing
 * information about the game rules and probabilities.
 * </p>
 *
 * <p>
 * Implementations are responsible for handling incoming requests,
 * delegating application operations and converting their results
 * into appropriate HTTP responses.
 * </p>
 */
@RestController
@RequestMapping("casino/slots/api/")
public interface IGameController {

    /**
     * Plays a new game.
     *
     * @param request the player ID and bet.
     * @return the completed game or an error response.
     */
    @PostMapping("play")
    ResponseEntity<?> play(@Valid @RequestBody PlayRequest request);

    /**
     * Retrieves a game by its ID.
     *
     * @param game_id the game ID.
     * @return the game or an error response.
     */
    @GetMapping("game/{game_id}")
    ResponseEntity<?> getGame(@Positive @PathVariable Long game_id);

    /**
     * Retrieves all games.
     *
     * @return the games.
     */
    @GetMapping("games")
    ResponseEntity<?> getGames();

    /**
     * Retrieves global game statistics from the casino's perspective.
     *
     * @return the statistics.
     */
    @GetMapping("games/stats")
    ResponseEntity<?> getStats();

    /**
     * Retrieves a player's game statistics.
     *
     * @param user_id the player ID.
     * @return the player's statistics or an error response.
     */
    @GetMapping("/stats/user/{user_id}")
    ResponseEntity<?> getPlayerStats(@Positive @PathVariable Long user_id);

    /**
     * Retrieves all games of a player.
     *
     * @param user_id the player ID.
     * @return the player's games.
     */
    @GetMapping("/games/user/{user_id}")
    ResponseEntity<?> getPlayerGames(@Positive @PathVariable Long user_id);

    //NOTE: The following two endpoints will serve static markdown files that are stored in the resources folder.

    /**
     * Retrieves the game rules.
     *
     * @return the rules in Markdown format.
     */
    @GetMapping(value = "info/rules", produces = "text/markdown")
    ResponseEntity<String> getRules();

    /**
     * Retrieves the game probabilities and gambling risks.
     *
     * @return the information in Markdown format.
     */
    @GetMapping(value = "info/chances", produces = "text/markdown")
    ResponseEntity<String> getChances();

    /**
     * Deletes a game by its ID.
     *
     * @param game_id the game ID.
     * @return confirmation of the deletion or an error response.
     */
    @DeleteMapping("/game/{game_id}")
    ResponseEntity<?> deleteGame(@Positive @PathVariable Long game_id);
}