package com.nightshade.casino.game.engine;

import java.util.stream.Stream;

import com.nightshade.casino.game.model.EModelError;
import com.nightshade.casino.game.utilities.IError;

class GameEngineTestCases {

    static Stream<IError> propagatedFailures() {

        return Stream.of(
            EModelError.INVALID_PLAYER_ID,
            EModelError.INVALID_PLAYER_BET
        );
    }
}
