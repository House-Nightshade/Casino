// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.factory.user;

import com.nightshade.casino.banking.model.user.IGameStateModel;
import com.nightshade.casino.banking.utilities.user.IError;
import com.nightshade.casino.banking.utilities.user.Result;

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
