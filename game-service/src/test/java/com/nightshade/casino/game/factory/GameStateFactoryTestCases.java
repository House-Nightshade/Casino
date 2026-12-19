// // Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

// package com.nightshade.casino.game.factory;

// import java.util.stream.Stream;

// import org.junit.jupiter.params.provider.Arguments;

// import com.nightshade.casino.game.model.EModelError;
// import com.nightshade.casino.game.utilities.IError;

// import static com.nightshade.casino.game.model.GameStateModelTestHelper.decimal;

// class GameStateFactoryTestCases {

//     static Stream<Arguments> failureCases() {

//         return Stream.of(
//             failure(new GameStateFactoryTestDataBuilder().withPlayerId(null).build(), EModelError.INVALID_PLAYER_ID),
//             failure(new GameStateFactoryTestDataBuilder().withPlayerCards(null).build(), EModelError.INVALID_PLAYER_CARDS),
//             failure(new GameStateFactoryTestDataBuilder().withPlayerBet(decimal("0")).build(), EModelError.INVALID_PLAYER_BET),
//             failure(new GameStateFactoryTestDataBuilder().withPayoutMultiplier(decimal("-1")).build(), EModelError.INVALID_PAYOUT_MULTIPLIER)
//         );
//     }

//     private static Arguments failure(GameStateFactoryTestData testData, IError expectedError) {

//         return Arguments.of(testData, expectedError);
//     }
// }
