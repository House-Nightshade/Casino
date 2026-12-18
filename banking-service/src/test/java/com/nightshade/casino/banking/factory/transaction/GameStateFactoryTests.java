// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.factory.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import com.nightshade.casino.banking.model.transaction.IGameStateModel;
import com.nightshade.casino.banking.utilities.transaction.IError;

import static com.nightshade.casino.banking.factory.transaction.GameStateFactoryTestHelper.create;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameStateFactoryTests {

    private static final String CASES = "com.nightshade.casino.banking.factory.transaction.GameStateFactoryTestCases#";

    private final GameStateFactory factory = new GameStateFactory();
    private final GameStateFactoryTestDataBuilder testDataBuilder = new GameStateFactoryTestDataBuilder();

    @Test
    void create_givenValidInput_whenCalled_thenReturnsSuccessResultWithGameState() {

        var result = create(factory, testDataBuilder.build());

        assertTrue(result.isSuccess());

        var gameState = result.getSuccessData();

        assertNotNull(gameState);
        assertInstanceOf(IGameStateModel.class, gameState);
        assertNull(gameState.getGameId());
    }

    @ParameterizedTest
    @MethodSource(CASES + "failureCases")
    void create_givenInvalidInput_whenCalled_thenReturnsFailureResultWithExpectedError(
        GameStateFactoryTestData testData,
        IError expectedError
    ) {

        var result = create(factory, testData);

        assertTrue(result.isFailure());
        assertEquals(expectedError, result.getFailureData());
        assertEquals(expectedError.getMessage(), result.getFailureData().getMessage());
    }
}
