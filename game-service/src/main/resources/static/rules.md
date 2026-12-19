# Slot Machine — Game Rules

## Overview

The Slot Machine is a simplified, single-round casino game played on a 3-by-3 grid. The player places one bet, the server randomly assigns one symbol to each of the nine positions, and the result is evaluated immediately.

The game uses six equally likely symbols arranged into three payout groups. Only four predefined lines can win, and every eligible line passes through the centre position. A line wins when all three of its symbols belong to the same symbol group; the symbols do not have to be identical.

The number of winning lines and the group of the centre symbol determine the payout rank. Each round is completed in one play operation. No player decision is required after the bet has been placed and the grid has been generated.

1. The player chooses a valid stake in chips.
2. The server accepts the bet and independently selects one symbol for each of the nine grid positions. Each of the six symbols has an equal probability of `1/6` at every position. Symbols may repeat; selection is with replacement, not from a deck.
3. The server evaluates the four eligible winning lines.
4. A line is counted as a win if all three symbols on that line belong to the same symbol group.
5. The server counts the number of winning lines and determines the payout group from the centre symbol.
6. The server assigns the corresponding payout rank, applies its multiplier, and returns the result.

A round with no winning line is `ZERO_LINES` and returns no chips. A round with one or more winning lines is classified by the number of winning lines and the group of the centre symbol.

## Symbols and symbol groups

Every individual symbol is equally likely to appear in every grid position. The groups are used only to evaluate winning lines and determine the payout rank.

| Symbol group | Symbols | Number of symbols |
|---|---|---:|
| `FRUITS` | `CHERRY`, `LEMON`, `ORANGE` | 3 |
| `BELL_DIAMOND` | `BELL`, `DIAMOND` | 2 |
| `SEVEN` | `SEVEN` | 1 |

The probability of each individual symbol at each position is `1/6` (approximately `16.666667%`). Therefore, the centre position belongs to `FRUITS` with probability `50%`, to `BELL_DIAMOND` with probability `33.333333%`, and to `SEVEN` with probability `16.666667%`.

## Grid positions and winning lines

The grid contains nine positions:

```text
TOP_LEFT       TOP_MIDDLE       TOP_RIGHT
MIDDLE_LEFT    CENTER           MIDDLE_RIGHT
BOTTOM_LEFT    BOTTOM_MIDDLE    BOTTOM_RIGHT
```

Only the following four lines are evaluated:

| Winning line | Positions |
|---|---|
| Middle horizontal | `MIDDLE_LEFT`, `CENTER`, `MIDDLE_RIGHT` |
| Middle vertical | `TOP_MIDDLE`, `CENTER`, `BOTTOM_MIDDLE` |
| Main diagonal | `TOP_LEFT`, `CENTER`, `BOTTOM_RIGHT` |
| Opposite diagonal | `TOP_RIGHT`, `CENTER`, `BOTTOM_LEFT` |

The top and bottom horizontal rows and the left and right vertical columns are not winning lines. No other combinations or partial matches are paid.

Every eligible line contains the `CENTER` position. A line wins when the three symbols on it belong to the same group. For example, `CHERRY`, `LEMON`, and `ORANGE` form a winning `FRUITS` line even though the three individual symbols are different.

Because all four lines share the centre position, every winning line in a round necessarily belongs to the group of the centre symbol. A round cannot contain a winning `FRUITS` line and a winning `SEVEN` line at the same time.

## Winning condition and payout-rank selection

The server first counts how many of the four eligible lines win:

- `0` winning lines: assign `ZERO_LINES`.
- `1` winning line: choose the one-line rank for the centre symbol's group.
- `2` winning lines: choose the two-line rank for the centre symbol's group.
- `3` winning lines: choose the three-line rank for the centre symbol's group.
- `4` winning lines: choose the four-line rank for the centre symbol's group.

The centre symbol determines the payout group:

- `CHERRY`, `LEMON`, or `ORANGE` → `FRUITS`.
- `BELL` or `DIAMOND` → `BELL_DIAMOND`.
- `SEVEN` → `SEVEN`.

The payout rank is therefore determined by two values: the number of winning lines and the group of the centre symbol. The `ZERO_LINES` rank is used whenever no line wins, regardless of the centre symbol.

## Payout ranks and multipliers

| Payout rank | Winning condition | Total payout multiplier |
|---|---|---:|
| `ZERO_LINES` | No winning line | 0× |
| `ONE_LINE_FRUITS` | Exactly 1 winning line; centre is `FRUITS` | 1.5318× |
| `ONE_LINE_BELL_DIAMOND` | Exactly 1 winning line; centre is `BELL_DIAMOND` | 1.9148× |
| `ONE_LINE_SEVEN` | Exactly 1 winning line; centre is `SEVEN` | 2.2977× |
| `TWO_LINES_FRUITS` | Exactly 2 winning lines; centre is `FRUITS` | 2.4509× |
| `TWO_LINES_BELL_DIAMOND` | Exactly 2 winning lines; centre is `BELL_DIAMOND` | 3.0636× |
| `TWO_LINES_SEVEN` | Exactly 2 winning lines; centre is `SEVEN` | 3.6763× |
| `THREE_LINES_FRUITS` | Exactly 3 winning lines; centre is `FRUITS` | 3.9214× |
| `THREE_LINES_BELL_DIAMOND` | Exactly 3 winning lines; centre is `BELL_DIAMOND` | 4.9018× |
| `THREE_LINES_SEVEN` | Exactly 3 winning lines; centre is `SEVEN` | 5.8821× |
| `FOUR_LINES_FRUITS` | All 4 lines win; centre is `FRUITS` | 6.2743× |
| `FOUR_LINES_BELL_DIAMOND` | All 4 lines win; centre is `BELL_DIAMOND` | 7.8428× |
| `FOUR_LINES_SEVEN` | All 4 lines win; centre is `SEVEN` | 9.4114× |

Multipliers represent the **total payout**, including the original stake. For example, a `1.5318×` payout on a 100-chip bet returns 153.18 chips in total, which is a net profit of 53.18 chips before any currency rounding. A `0×` payout returns nothing and loses the full 100-chip bet.

All non-zero multipliers are greater than `1×`. Therefore, every non-zero payout rank produces a net profit before monetary rounding. A round with at least one winning line is a winning round under these rules; `ZERO_LINES` loses the full bet.

The multiplier for a given group increases with the number of winning lines. For the same number of winning lines, `FRUITS` has the lowest multiplier, `BELL_DIAMOND` has a higher multiplier, and `SEVEN` has the highest multiplier. The multipliers are game-specific and are not standard slot-machine payouts.

The displayed multipliers are rounded to four decimal places. The effective return can change slightly if each payout is rounded to cents or another accounting unit. Use exact decimal or integer minor-unit arithmetic and define the rounding policy explicitly. Do not silently change the multipliers or payout rounding without recalculating the theoretical RTP and house edge.

## Example

The following grid has a `FRUITS` symbol in the centre and exactly two winning lines:

```text
CHERRY     BELL       LEMON
ORANGE     CHERRY     LEMON
DIAMOND    ORANGE     CHERRY
```

- **Stake:** 100 chips
- **Centre symbol:** `CHERRY` (`FRUITS`)
- **Winning middle horizontal line:** `ORANGE` – `CHERRY` – `LEMON` (`FRUITS`)
- **Winning main diagonal:** `CHERRY` – `CHERRY` – `CHERRY` (`FRUITS`)
- **Other two lines:** No win, because their symbols do not all belong to `FRUITS`
- **Number of winning lines:** 2
- **Payout rank:** `TWO_LINES_FRUITS`
- **Multiplier:** 2.4509×
- **Total payout:** 245.09 chips
- **Net profit:** 145.09 chips

The server, not the client, must generate the grid, evaluate the winning lines, select the payout rank, and calculate the payout. Use an unbiased random-number generator on the server. Validate the stake, use exact decimal or integer minor-unit arithmetic for payouts, and protect balance-changing operations against duplicate requests. If a separate banking or account service manages the player's balance, the stake debit and payout credit must be coordinated safely with the game result.

## Game characteristics

- A 3-by-3 grid with nine independently generated positions
- Six equally likely symbols: `CHERRY`, `LEMON`, `ORANGE`, `BELL`, `DIAMOND`, and `SEVEN`
- Three symbol groups: `FRUITS`, `BELL_DIAMOND`, and `SEVEN`
- Four eligible winning lines: middle horizontal, middle vertical, and both diagonals
- Every eligible winning line passes through the centre position
- A line wins when all three symbols belong to the same group; identical symbols are not required
- The payout rank depends on the number of winning lines and the centre symbol's group
- One bet and one automatic evaluation per round; no player decisions after the grid is generated
- Theoretical winning-round probability: approximately 48.479295%
- Theoretical Return to Player (RTP): approximately 99.500484%
- Theoretical house edge: approximately 0.499516%

See http://localhost:8080/casino/slots/api/chances for the exact probabilities and gambling-risk explanation.