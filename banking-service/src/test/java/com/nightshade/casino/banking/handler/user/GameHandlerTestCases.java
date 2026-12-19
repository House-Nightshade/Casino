// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.handler.user;

import java.util.stream.Stream;

import com.nightshade.casino.banking.model.user.EModelError;
import com.nightshade.casino.banking.repository.user.ERepositoryError;
import com.nightshade.casino.banking.utilities.user.IError;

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
