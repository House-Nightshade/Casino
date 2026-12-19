// // Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

// package com.nightshade.casino.banking.handler.transaction;

// import java.math.BigDecimal;
// import java.util.List;

// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.extension.ExtendWith;
// import org.junit.jupiter.params.ParameterizedTest;
// import org.junit.jupiter.params.provider.MethodSource;
// import org.mockito.InjectMocks;
// import org.mockito.Mock;
// import org.mockito.junit.jupiter.MockitoExtension;

// import com.nightshade.casino.banking.engine.transaction.IGameEngine;
// import com.nightshade.casino.banking.model.transaction.IGameStateModel;
// import com.nightshade.casino.banking.repository.transaction.ERepositoryError;
// import com.nightshade.casino.banking.repository.transaction.IGameStateRepository;
// import com.nightshade.casino.banking.service.transaction.EServiceError;
// import com.nightshade.casino.banking.service.transaction.IUserService;
// import com.nightshade.casino.banking.utilities.transaction.IError;
// import com.nightshade.casino.banking.utilities.transaction.Result;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertIterableEquals;
// import static org.junit.jupiter.api.Assertions.assertSame;
// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.mockito.Mockito.times;
// import static org.mockito.Mockito.verify;
// import static org.mockito.Mockito.verifyNoMoreInteractions;
// import static org.mockito.Mockito.when;

// @ExtendWith(MockitoExtension.class)
// class GameHandlerTests {

//     private static final String CASES = "com.nightshade.casino.banking.handler.transaction.GameHandlerTestCases#";
//     private static final Long PLAYER_ID = 1L;
//     private static final Long GAME_ID = 5L;
//     private static final BigDecimal PLAYER_BET = new BigDecimal("10.00");

//     @Mock private IGameEngine gameEngine;
//     @Mock private IGameStateRepository gameStateRepository;
//     @Mock private IUserService userService;
//     @Mock private IGameStateModel playedGame;
//     @Mock private IGameStateModel persistedGame;

//     @InjectMocks
//     private GameHandler gameHandler;

//     @Test
//     void play_whenPlayerExistsAndGameIsPersisted_thenReturnsSuccessResultWithPersistedGame() {

//         when(userService.exists(PLAYER_ID)).thenReturn(Result.success(true));
//         when(gameEngine.play(PLAYER_ID, PLAYER_BET)).thenReturn(Result.success(playedGame));
//         when(gameStateRepository.save(playedGame)).thenReturn(Result.success(persistedGame));

//         var result = gameHandler.play(PLAYER_ID, PLAYER_BET);

//         assertTrue(result.isSuccess());
//         assertSame(persistedGame, result.getSuccessData());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verify(gameEngine, times(1)).play(PLAYER_ID, PLAYER_BET);
//         verify(gameStateRepository, times(1)).save(playedGame);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void play_whenPlayerIsMissing_thenReturnsFailureResultWithPlayerNotFoundError() {

//         when(userService.exists(PLAYER_ID)).thenReturn(Result.success(false));

//         var result = gameHandler.play(PLAYER_ID, PLAYER_BET);

//         assertTrue(result.isFailure());
//         assertEquals(EHandlerError.PLAYER_NOT_FOUND, result.getFailureData());
//         assertEquals(EHandlerError.PLAYER_NOT_FOUND.getMessage(), result.getFailureData().getMessage());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void play_whenUserVerificationFails_thenReturnsThatFailure() {

//         when(userService.exists(PLAYER_ID))
//             .thenReturn(Result.failure(EServiceError.VERIFICATION_FAILED));

//         var result = gameHandler.play(PLAYER_ID, PLAYER_BET);

//         assertTrue(result.isFailure());
//         assertEquals(EServiceError.VERIFICATION_FAILED, result.getFailureData());
//         assertEquals(EServiceError.VERIFICATION_FAILED.getMessage(), result.getFailureData().getMessage());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @ParameterizedTest
//     @MethodSource(CASES + "propagatedEngineFailures")
//     void play_whenEngineReturnsFailure_thenReturnsThatFailure(IError expectedError) {

//         when(userService.exists(PLAYER_ID)).thenReturn(Result.success(true));
//         when(gameEngine.play(PLAYER_ID, PLAYER_BET)).thenReturn(Result.failure(expectedError));

//         var result = gameHandler.play(PLAYER_ID, PLAYER_BET);

//         assertTrue(result.isFailure());
//         assertEquals(expectedError, result.getFailureData());
//         assertEquals(expectedError.getMessage(), result.getFailureData().getMessage());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verify(gameEngine, times(1)).play(PLAYER_ID, PLAYER_BET);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void play_whenPersistenceFails_thenReturnsThatFailure() {

//         when(userService.exists(PLAYER_ID)).thenReturn(Result.success(true));
//         when(gameEngine.play(PLAYER_ID, PLAYER_BET)).thenReturn(Result.success(playedGame));
//         when(gameStateRepository.save(playedGame))
//             .thenReturn(Result.failure(ERepositoryError.PERSISTENCE_FAILED));

//         var result = gameHandler.play(PLAYER_ID, PLAYER_BET);

//         assertTrue(result.isFailure());
//         assertEquals(ERepositoryError.PERSISTENCE_FAILED, result.getFailureData());
//         assertEquals(ERepositoryError.PERSISTENCE_FAILED.getMessage(), result.getFailureData().getMessage());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verify(gameEngine, times(1)).play(PLAYER_ID, PLAYER_BET);
//         verify(gameStateRepository, times(1)).save(playedGame);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void getGame_whenGameExists_thenReturnsSuccessResultWithGame() {

//         when(gameStateRepository.findById(GAME_ID)).thenReturn(Result.success(persistedGame));

//         var result = gameHandler.getGame(GAME_ID);

//         assertTrue(result.isSuccess());
//         assertSame(persistedGame, result.getSuccessData());
//         verify(gameStateRepository, times(1)).findById(GAME_ID);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @ParameterizedTest
//     @MethodSource(CASES + "propagatedGameLookupFailures")
//     void getGame_whenRepositoryReturnsFailure_thenReturnsThatFailure(IError expectedError) {

//         when(gameStateRepository.findById(GAME_ID)).thenReturn(Result.failure(expectedError));

//         var result = gameHandler.getGame(GAME_ID);

//         assertTrue(result.isFailure());
//         assertEquals(expectedError, result.getFailureData());
//         assertEquals(expectedError.getMessage(), result.getFailureData().getMessage());
//         verify(gameStateRepository, times(1)).findById(GAME_ID);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void getGames_whenGamesExist_thenReturnsSuccessResultWithGames() {

//         when(gameStateRepository.findAll()).thenReturn(Result.success(List.of(persistedGame)));

//         var result = gameHandler.getGames();

//         assertTrue(result.isSuccess());
//         assertIterableEquals(List.of(persistedGame), result.getSuccessData());
//         verify(gameStateRepository, times(1)).findAll();
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void getGames_whenNoGamesExist_thenReturnsSuccessResultWithEmptyCollection() {

//         when(gameStateRepository.findAll()).thenReturn(Result.success(List.of()));

//         var result = gameHandler.getGames();

//         assertTrue(result.isSuccess());
//         assertIterableEquals(List.of(), result.getSuccessData());
//         verify(gameStateRepository, times(1)).findAll();
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void getGames_whenRetrievalFails_thenReturnsThatFailure() {

//         when(gameStateRepository.findAll())
//             .thenReturn(Result.failure(ERepositoryError.RETRIEVAL_FAILED));

//         var result = gameHandler.getGames();

//         assertTrue(result.isFailure());
//         assertEquals(ERepositoryError.RETRIEVAL_FAILED, result.getFailureData());
//         assertEquals(ERepositoryError.RETRIEVAL_FAILED.getMessage(), result.getFailureData().getMessage());
//         verify(gameStateRepository, times(1)).findAll();
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void getPlayerGames_whenPlayerHasGames_thenReturnsSuccessResultWithThoseGames() {

//         when(userService.exists(PLAYER_ID)).thenReturn(Result.success(true));
//         when(gameStateRepository.findAllByPlayerId(PLAYER_ID))
//             .thenReturn(Result.success(List.of(persistedGame)));

//         var result = gameHandler.getPlayerGames(PLAYER_ID);

//         assertTrue(result.isSuccess());
//         assertIterableEquals(List.of(persistedGame), result.getSuccessData());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verify(gameStateRepository, times(1)).findAllByPlayerId(PLAYER_ID);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void getPlayerGames_whenPlayerHasNoGames_thenReturnsSuccessResultWithEmptyCollection() {

//         when(userService.exists(PLAYER_ID)).thenReturn(Result.success(true));
//         when(gameStateRepository.findAllByPlayerId(PLAYER_ID)).thenReturn(Result.success(List.of()));

//         var result = gameHandler.getPlayerGames(PLAYER_ID);

//         assertTrue(result.isSuccess());
//         assertIterableEquals(List.of(), result.getSuccessData());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verify(gameStateRepository, times(1)).findAllByPlayerId(PLAYER_ID);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void getPlayerGames_whenPlayerIsMissing_thenReturnsFailureResultWithPlayerNotFoundError() {

//         when(userService.exists(PLAYER_ID)).thenReturn(Result.success(false));

//         var result = gameHandler.getPlayerGames(PLAYER_ID);

//         assertTrue(result.isFailure());
//         assertEquals(EHandlerError.PLAYER_NOT_FOUND, result.getFailureData());
//         assertEquals(EHandlerError.PLAYER_NOT_FOUND.getMessage(), result.getFailureData().getMessage());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void getPlayerGames_whenUserVerificationFails_thenReturnsThatFailure() {

//         when(userService.exists(PLAYER_ID))
//             .thenReturn(Result.failure(EServiceError.VERIFICATION_FAILED));

//         var result = gameHandler.getPlayerGames(PLAYER_ID);

//         assertTrue(result.isFailure());
//         assertEquals(EServiceError.VERIFICATION_FAILED, result.getFailureData());
//         assertEquals(EServiceError.VERIFICATION_FAILED.getMessage(), result.getFailureData().getMessage());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }

//     @Test
//     void getPlayerGames_whenRetrievalFails_thenReturnsThatFailure() {

//         when(userService.exists(PLAYER_ID)).thenReturn(Result.success(true));
//         when(gameStateRepository.findAllByPlayerId(PLAYER_ID))
//             .thenReturn(Result.failure(ERepositoryError.RETRIEVAL_FAILED));

//         var result = gameHandler.getPlayerGames(PLAYER_ID);

//         assertTrue(result.isFailure());
//         assertEquals(ERepositoryError.RETRIEVAL_FAILED, result.getFailureData());
//         assertEquals(ERepositoryError.RETRIEVAL_FAILED.getMessage(), result.getFailureData().getMessage());
//         verify(userService, times(1)).exists(PLAYER_ID);
//         verify(gameStateRepository, times(1)).findAllByPlayerId(PLAYER_ID);
//         verifyNoMoreInteractions(userService, gameEngine, gameStateRepository);
//     }
// }
