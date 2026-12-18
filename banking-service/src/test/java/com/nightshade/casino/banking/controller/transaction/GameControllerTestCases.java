// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.controller.transaction;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;
import org.springframework.http.HttpStatus;

import com.nightshade.casino.banking.handler.transaction.EHandlerError;
import com.nightshade.casino.banking.model.transaction.EModelError;
import com.nightshade.casino.banking.repository.transaction.ERepositoryError;
import com.nightshade.casino.banking.service.transaction.EServiceError;
import com.nightshade.casino.banking.utilities.transaction.IError;

final class GameControllerTestCases {

    static Stream<Arguments> playFailures() {

        return Stream.of(
            failure(EModelError.INVALID_PLAYER_ID, HttpStatus.BAD_REQUEST),
            failure(EHandlerError.PLAYER_NOT_FOUND, HttpStatus.NOT_FOUND),
            failure(EServiceError.VERIFICATION_FAILED, HttpStatus.INTERNAL_SERVER_ERROR),
            failure(ERepositoryError.PERSISTENCE_FAILED, HttpStatus.INTERNAL_SERVER_ERROR)
        );
    }

    static Stream<Arguments> gameLookupFailures() {

        return Stream.of(
            failure(ERepositoryError.GAME_NOT_FOUND, HttpStatus.NOT_FOUND),
            failure(ERepositoryError.RETRIEVAL_FAILED, HttpStatus.INTERNAL_SERVER_ERROR)
        );
    }

    static Stream<Arguments> playerGameFailures() {

        return Stream.of(
            failure(EHandlerError.PLAYER_NOT_FOUND, HttpStatus.NOT_FOUND),
            failure(EServiceError.VERIFICATION_FAILED, HttpStatus.INTERNAL_SERVER_ERROR),
            failure(ERepositoryError.RETRIEVAL_FAILED, HttpStatus.INTERNAL_SERVER_ERROR)
        );
    }

    private static Arguments failure(IError expectedError, HttpStatus expectedStatus) {

        return Arguments.of(expectedError, expectedStatus);
    }
}
