package com.nightshade.casino.game.factory;

import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

class GameStateFactoryTestHelper {

    private GameStateFactoryTestHelper() {

    }

    static Result<IGameStateModel, IError> create(
        GameStateFactory factory,
        GameStateFactoryTestData testData
    ) {

        return factory.create(
            testData.playerId(),
            testData.playerBet(),
            testData.playerCards(),
            testData.payoutMultiplier()
        );
    }
}
