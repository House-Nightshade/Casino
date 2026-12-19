//Datei übernommen aus der Vorlage aus Github und bereits angepasst
package com.nightshade.casino.game.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import com.nightshade.casino.game.model.components.SymbolRecord;
import com.nightshade.casino.game.model.components.ESlotLine;
import com.nightshade.casino.game.model.components.ESlotSymbol;
import com.nightshade.casino.game.model.components.ESlotSymbolCategory;
import com.nightshade.casino.game.model.components.ESlotRank;
import com.nightshade.casino.game.model.components.ESlotPosition;
import com.nightshade.casino.game.utilities.ErrorResult;
import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class GameStateModel implements IGameStateModel {

    private static final int SLOTS_SIZE = 9;
    private static final int BET_SCALE = 2;
    private static final int MULTIPLIER_SCALE = 4;
    private static final int PAYOUT_SCALE = 2;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long gameId;

    private Long playerId;

    @ElementCollection
    private List<SymbolRecord> playerSymbols;

    private List<ESlotLine> matchingLines;

    private ESlotSymbolCategory centerSymbolCategory;

    private ESlotRank slotRank;

    private BigDecimal playerBet;

    private BigDecimal payoutMultiplier;

    protected GameStateModel() {
    }

    private GameStateModel(
        Long playerId,
        List<SymbolRecord> playerSymbols,
        List<ESlotLine> matchingLines,
        ESlotSymbolCategory centerSymbolCategory,
        ESlotRank slotRank,
        BigDecimal playerBet,
        BigDecimal payoutMultiplier
    ) {

        this.playerId = playerId;
        this.playerSymbols = playerSymbols;
        this.matchingLines = matchingLines;
        this.centerSymbolCategory = centerSymbolCategory;
        this.slotRank = slotRank;
        this.playerBet = playerBet;
        this.payoutMultiplier = payoutMultiplier;
    }

    public static Result<IGameStateModel, IError> create(
        Long playerId,
        Iterable<SymbolRecord> playerSymbols,
        BigDecimal playerBet,
        BigDecimal payoutMultiplier
    ) {

        var playerIdValidationResult = validatePlayerId(playerId);

        if (playerIdValidationResult.isFailure()) {

            return Result.failure(playerIdValidationResult);
        }

        var playerSymbolsValidationResult = validatePlayerSymbols(playerSymbols);

        if (playerSymbolsValidationResult.isFailure()) {

            return Result.failure(playerSymbolsValidationResult);
        }

        var playerBetValidationResult = validatePlayerBet(playerBet);

        if (playerBetValidationResult.isFailure()) {

            return Result.failure(playerBetValidationResult);
        }

        var payoutMultiplierValidationResult = validatePayoutMultiplier(payoutMultiplier);

        if (payoutMultiplierValidationResult.isFailure()) {

            return Result.failure(payoutMultiplierValidationResult);
        }

        var symbols = new ArrayList<SymbolRecord>(SLOTS_SIZE);

        playerSymbols.forEach(symbols::add);

        var copiedSymbols = new ArrayList<>(symbols);

        return Result.success(new GameStateModel(
            playerId,
            copiedSymbols,
            lines(copiedSymbols),
            getMiddleCenterSymbol(copiedSymbols).getCategory(),
            rank(copiedSymbols),
            playerBet.setScale(BET_SCALE),
            payoutMultiplier.setScale(MULTIPLIER_SCALE)
        ));
    }

    @Override
    public Long getGameId() {

        return gameId;
    }

    @Override
    public Long getPlayerId() {

        return playerId;
    }

    @Override
    public Iterable<SymbolRecord> getPlayerSymbols() {

        return playerSymbols;
    }

    @Override
    public Iterable<ESlotLine> getMatchingLines() {
        return matchingLines;
    }

    @Override
    public ESlotRank getSlotRank() {

        return slotRank;
    }

    @Override
    public ESlotSymbolCategory getCenterSymbolCategory() {
        return centerSymbolCategory;
    }

    @Override
    public BigDecimal getPlayerBet() {

        return playerBet;
    }

    @Override
    public BigDecimal getPlayerPayout() {

        return playerBet
            .multiply(payoutMultiplier)
            .setScale(PAYOUT_SCALE, RoundingMode.DOWN);
    }

    @Override
    public BigDecimal getPlayerNetProfit() {

        return getPlayerPayout().subtract(playerBet);
    }

    @Override
    public BigDecimal getPayoutMultiplier() {

        return payoutMultiplier;
    }

    private static ErrorResult<IError> validatePlayerId(Long playerId) {

        if (playerId == null || playerId <= 0) {

            return ErrorResult.failure(EModelError.INVALID_PLAYER_ID);
        }

        return ErrorResult.success();
    }

    private static ErrorResult<IError> validatePlayerSymbols(Iterable<SymbolRecord> playerSymbols) {

        if (playerSymbols == null) {

            return ErrorResult.failure(EModelError.INVALID_PLAYER_SYMBOLS);
        }

        var taken = new HashSet<ESlotPosition>();
        var count = 0;

        for (var symbol : playerSymbols) {

            if (symbol == null || !taken.add(symbol.getPosition())) {

                return ErrorResult.failure(EModelError.INVALID_PLAYER_SYMBOLS);
            }

            count++;
        }

        if (count != SLOTS_SIZE) {

            return ErrorResult.failure(EModelError.INVALID_PLAYER_SYMBOLS);
        }

        return ErrorResult.success();
    }

    private static ErrorResult<IError> validatePlayerBet(BigDecimal playerBet) {

        if (playerBet == null || playerBet.signum() <= 0 || playerBet.stripTrailingZeros().scale() > BET_SCALE) {

            return ErrorResult.failure(EModelError.INVALID_PLAYER_BET);
        }

        return ErrorResult.success();
    }

    private static ErrorResult<IError> validatePayoutMultiplier(BigDecimal payoutMultiplier) {

        if (payoutMultiplier == null || payoutMultiplier.signum() < 0 || payoutMultiplier.stripTrailingZeros().scale() > MULTIPLIER_SCALE) {

            return ErrorResult.failure(EModelError.INVALID_PAYOUT_MULTIPLIER);
        }

        return ErrorResult.success();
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

}