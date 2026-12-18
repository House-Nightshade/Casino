// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.repository.transaction;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nightshade.casino.banking.model.transaction.GameStateModel;

/**
 * Defines the intended Spring Data JPA repository contract
 * for the concrete game state entity.
 *
 * <p>
 * This interface represents the framework-specific persistence
 * mechanism used by the game state repository implementation.
 * </p>
 *
 * <p>
 * Application components should access persistent game data
 * through {@link IGameStateRepository} rather than depending
 * directly on this interface.
 * </p>
 *
 * @see IGameStateRepository
 */
public interface IGameStateJPARepository extends JpaRepository<GameStateModel, Long>{
    
}