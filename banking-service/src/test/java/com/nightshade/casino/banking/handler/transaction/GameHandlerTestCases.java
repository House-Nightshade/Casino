package com.nightshade.casino.banking.handler.transaction;

import java.util.stream.Stream;

import com.nightshade.casino.game.model.transaction.EModelError;
import com.nightshade.casino.game.repository.transaction.ERepositoryError;
import com.nightshade.casino.game.utilities.transaction.IError;

final class GameHandlerTestCases {

    static Stream<IError> propagatedEngineFailures() {

        return Stream.of(
            EModelError.INVALID_PLAYER_ID,
            EModelError.INVALID_PLAYER_BET
        );
    }

    static Stream<IError> propagatedGameLookupFailures() {

        return Stream.of(
            ERepositoryError.GAME_NOT_FOUND,
            ERepositoryError.RETRIEVAL_FAILED
        );
    }
}
