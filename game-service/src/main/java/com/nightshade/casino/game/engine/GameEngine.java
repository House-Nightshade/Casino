// Datei übernommen aus der Vorlage aus Github und bereits angepasst
package com.nightshade.casino.game.engine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import com.nightshade.casino.game.factory.IGameStateFactory;
import com.nightshade.casino.game.model.IGameStateModel;
import com.nightshade.casino.game.model.components.SymbolRecord;
import com.nightshade.casino.game.model.components.ESlotLine;
import com.nightshade.casino.game.model.components.ESlotPosition;
import com.nightshade.casino.game.model.components.ESlotRank;
import com.nightshade.casino.game.model.components.ESlotSymbol;
import com.nightshade.casino.game.model.components.ESlotSymbolCategory;
import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

public class GameEngine implements IGameEngine {

    private final IGameStateFactory gameStateFactory;

    public GameEngine(IGameStateFactory gameStateFactory) {

        this.gameStateFactory = gameStateFactory;
    }

    @Override
    public Result<IGameStateModel, IError> play(Long playerId, BigDecimal playerBet) {

        var playerSymbols = deal();
        var symbolRank = rank(playerSymbols);

        return gameStateFactory.create(
            playerId,
            playerBet,
            playerSymbols,
            multiplier(symbolRank)
        );
    }

    private Iterable<SymbolRecord> deal() {

        var symbols = new ArrayList<SymbolRecord>();
        var availableSymbols = ESlotSymbol.values();
    
        for (var position : ESlotPosition.values()) {
    
            var randomSymbol = availableSymbols[
                ThreadLocalRandom.current()
                        .nextInt(availableSymbols.length)
            ];

            symbols.add(new SymbolRecord(randomSymbol, position));
        }

        return Collections.unmodifiableList(symbols);
    }

    private static ESlotRank rank(Iterable<SymbolRecord> playerSymbols) {
        ESlotSymbolCategory centerSymbol = getMiddleCenterSymbol(playerSymbols).getCategory();
        int numberOfMatchingLines = lines(playerSymbols).size();
        if (numberOfMatchingLines == 0) {
            return ESlotRank.ZERO_LINES;
        }
        switch(numberOfMatchingLines + "_" + centerSymbol) {
            case "1_FRUITS":
                return ESlotRank.ONE_LINE_FRUITS;
            case "1_GEMS":
                return ESlotRank.ONE_LINE_GEMS;
            case "1_SEVEN":
                return ESlotRank.ONE_LINE_SEVEN;
            case "2_FRUITS":
                return ESlotRank.TWO_LINES_FRUITS;
            case "2_GEMS":
                return ESlotRank.TWO_LINES_GEMS;
            case "2_SEVEN":
                return ESlotRank.TWO_LINES_SEVEN;
            case "3_FRUITS":
                return ESlotRank.THREE_LINES_FRUITS;
            case "3_GEMS":
                return ESlotRank.THREE_LINES_GEMS;
            case "3_SEVEN":
                return ESlotRank.THREE_LINES_SEVEN;
            case "4_FRUITS":
                return ESlotRank.FOUR_LINES_FRUITS;
            case "4_GEMS":
                return ESlotRank.FOUR_LINES_GEMS;
            case "4_SEVEN":
                return ESlotRank.FOUR_LINES_SEVEN;
            default:
                throw new IllegalStateException("Unexpected number of matching lines: " + numberOfMatchingLines);
        }
    }

    private static List<ESlotLine> lines(Iterable<SymbolRecord> playerSymbols) {
        List<ESlotLine> matchingLines = new ArrayList<>();
        if (isHorizontal(playerSymbols)) matchingLines.add(ESlotLine.HORIZONTAL);
        if (isVertical(playerSymbols)) matchingLines.add(ESlotLine.VERTICAL);
        if (isDiagonalUpperLeftToLowerRight(playerSymbols)) matchingLines.add(ESlotLine.DIAGONAL_UPPER_LEFT_TO_LOWER_RIGHT);
        if (isDiagonalUpperRightToLowerLeft(playerSymbols)) matchingLines.add(ESlotLine.DIAGONAL_UPPER_RIGHT_TO_LOWER_LEFT);

        return matchingLines;
    }

    private static ESlotSymbol getMiddleCenterSymbol(Iterable<SymbolRecord> playerSymbols) {
        for (var symbol : playerSymbols) {
            if (symbol.getPosition() == ESlotPosition.MIDDLE_CENTER) {
                return symbol.getSymbol();
            }
        }
        return null; 
    }

    private static ESlotSymbol getMiddleLeftSymbol(Iterable<SymbolRecord> playerSymbols) {
        for (var symbol : playerSymbols) {
            if (symbol.getPosition() == ESlotPosition.MIDDLE_LEFT) {
                return symbol.getSymbol();
            }
        }
        return null; 
    }

    private static ESlotSymbol getMiddleRightSymbol(Iterable<SymbolRecord> playerSymbols) {
        for (var symbol : playerSymbols) {
            if (symbol.getPosition() == ESlotPosition.MIDDLE_RIGHT) {
                return symbol.getSymbol();
            }
        }
        return null; 
    }

    private static ESlotSymbol getUpperLeftSymbol(Iterable<SymbolRecord> playerSymbols) {
        for (var symbol : playerSymbols) {
            if (symbol.getPosition() == ESlotPosition.UPPER_LEFT) {
                return symbol.getSymbol();
            }
        }
        return null; 
    }

    private static ESlotSymbol getUpperCenterSymbol(Iterable<SymbolRecord> playerSymbols) {
        for (var symbol : playerSymbols) {
            if (symbol.getPosition() == ESlotPosition.UPPER_CENTER) {
                return symbol.getSymbol();
            }
        }
        return null; 
    }

    private static ESlotSymbol getUpperRightSymbol(Iterable<SymbolRecord> playerSymbols) {
        for (var symbol : playerSymbols) {
            if (symbol.getPosition() == ESlotPosition.UPPER_RIGHT) {
                return symbol.getSymbol();
            }
        }
        return null; 
    }

    private static ESlotSymbol getLowerLeftSymbol(Iterable<SymbolRecord> playerSymbols) {
        for (var symbol : playerSymbols) {
            if (symbol.getPosition() == ESlotPosition.LOWER_LEFT) {
                return symbol.getSymbol();
            }
        }
        return null; 
    }

    private static ESlotSymbol getLowerCenterSymbol(Iterable<SymbolRecord> playerSymbols) {
        for (var symbol : playerSymbols) {
            if (symbol.getPosition() == ESlotPosition.LOWER_CENTER) {
                return symbol.getSymbol();
            }
        }
        return null; 
    }

    private static ESlotSymbol getLowerRightSymbol(Iterable<SymbolRecord> playerSymbols) {
        for (var symbol : playerSymbols) {
            if (symbol.getPosition() == ESlotPosition.LOWER_RIGHT) {
                return symbol.getSymbol();
            }
        }
        return null; 
    }

    private static boolean isHorizontal(Iterable<SymbolRecord> playerSymbols) {
        if (getMiddleCenterSymbol(playerSymbols).getCategory() == getMiddleLeftSymbol(playerSymbols).getCategory() 
            && getMiddleCenterSymbol(playerSymbols).getCategory() == getMiddleRightSymbol(playerSymbols).getCategory())
            return true;
        return false;
    }

    private static boolean isVertical(Iterable<SymbolRecord> playerSymbols) {
        if (getMiddleCenterSymbol(playerSymbols).getCategory() == getUpperCenterSymbol(playerSymbols).getCategory() 
            && getMiddleCenterSymbol(playerSymbols).getCategory() == getLowerCenterSymbol(playerSymbols).getCategory())
            return true;
        return false;
    }

    private static boolean isDiagonalUpperLeftToLowerRight(Iterable<SymbolRecord> playerSymbols) {
        if (getMiddleCenterSymbol(playerSymbols).getCategory() == getUpperLeftSymbol(playerSymbols).getCategory() 
            && getMiddleCenterSymbol(playerSymbols).getCategory() == getLowerRightSymbol(playerSymbols).getCategory())
            return true;
        return false;
    }

    private static boolean isDiagonalUpperRightToLowerLeft(Iterable<SymbolRecord> playerSymbols) {
        if (getMiddleCenterSymbol(playerSymbols).getCategory() == getUpperRightSymbol(playerSymbols).getCategory() 
            && getMiddleCenterSymbol(playerSymbols).getCategory() == getLowerLeftSymbol(playerSymbols).getCategory())
            return true;
        return false;
    }


    private static BigDecimal multiplier(ESlotRank slotRank) {

        var multiplier = switch (slotRank) {

            case ZERO_LINES -> "0";
            case ONE_LINE_FRUITS -> "1.5318";
            case ONE_LINE_GEMS -> "1.9148";
            case ONE_LINE_SEVEN -> "2.2977";
            case TWO_LINES_FRUITS -> "2.4509";
            case TWO_LINES_GEMS -> "3.0636";
            case TWO_LINES_SEVEN -> "3.6763";
            case THREE_LINES_FRUITS -> "3.9214";
            case THREE_LINES_GEMS -> "4.9018";
            case THREE_LINES_SEVEN -> "5.8821";
            case FOUR_LINES_FRUITS -> "6.2743";
            case FOUR_LINES_GEMS -> "7.8428";
            case FOUR_LINES_SEVEN -> "9.4114";
        };

        return new BigDecimal(multiplier);
    }

}