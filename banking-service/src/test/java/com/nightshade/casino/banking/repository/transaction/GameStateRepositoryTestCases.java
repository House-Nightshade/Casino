// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.repository.transaction;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;
import org.springframework.dao.DataAccessResourceFailureException;

import com.nightshade.casino.banking.utilities.transaction.IError;

class GameStateRepositoryTestCases {

    static Stream<Arguments> persistenceFailures() {

        return Stream.of(
            failure(new DataAccessResourceFailureException("database unavailable"), ERepositoryError.PERSISTENCE_FAILED)
        );
    }

    static Stream<Arguments> retrievalFailures() {

        return Stream.of(
            failure(new DataAccessResourceFailureException("database unavailable"), ERepositoryError.RETRIEVAL_FAILED)
        );
    }

    private static Arguments failure(RuntimeException jpaFailure, IError expectedError) {

        return Arguments.of(jpaFailure, expectedError);
    }
}
