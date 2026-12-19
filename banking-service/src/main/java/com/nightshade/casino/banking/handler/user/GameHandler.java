// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.handler.user;

// import java.math.BigDecimal;

// import com.nightshade.casino.banking.engine.user.IGameEngine;
// import com.nightshade.casino.banking.model.user.IGameStateModel;
// import com.nightshade.casino.banking.repository.user.IGameStateRepository;
// import com.nightshade.casino.banking.service.user.IUserService;
// import com.nightshade.casino.banking.utilities.user.ErrorResult;
// import com.nightshade.casino.banking.utilities.user.IError;
// import com.nightshade.casino.banking.utilities.user.Result;

// public class GameHandler implements IGameHandler {

//     private final IGameEngine gameEngine;
//     private final IGameStateRepository gameStateRepository;
//     private final IUserService userService;

//     public GameHandler(
//         IGameEngine gameEngine,
//         IGameStateRepository gameStateRepository,
//         IUserService userService
//     ) {

//         this.gameEngine = gameEngine;
//         this.gameStateRepository = gameStateRepository;
//         this.userService = userService;
//     }

//     @Override
//     public Result<IGameStateModel, IError> play(Long playerId, BigDecimal playerBet) {

//         var playerError = verifyPlayer(playerId);

//         if (playerError.isFailure()) {

//             return Result.failure(playerError);
//         }

//         var playedGame = gameEngine.play(playerId, playerBet);

//         if (playedGame.isFailure()) {

//             return Result.failure(playedGame);
//         }

//         return gameStateRepository.save(playedGame.getSuccessData());
//     }

//     @Override
//     public Result<IGameStateModel, IError> getGame(Long id) {

//         return gameStateRepository.findById(id);
//     }

//     @Override
//     public Result<Iterable<IGameStateModel>, IError> getGames() {

//         return gameStateRepository.findAll();
//     }

//     @Override
//     public Result<Iterable<IGameStateModel>, IError> getPlayerGames(Long id) {

//         var playerError = verifyPlayer(id);

//         if (playerError.isFailure()) {

//             return Result.failure(playerError);
//         }

//         return gameStateRepository.findAllByPlayerId(id);
//     }

//     private ErrorResult<IError> verifyPlayer(Long playerId) {

//         var player = userService.exists(playerId);

//         if (player.isFailure()) {

//             return ErrorResult.failure(player.getFailureData());
//         }

//         if (!player.getSuccessData()) {

//             return ErrorResult.failure(EHandlerError.PLAYER_NOT_FOUND);
//         }

//         return ErrorResult.success();
//     }
// }