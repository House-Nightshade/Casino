# Slot Machine — Probabilities, House Edge, and Gambling Risks

## Important gambling warning

Gambling is not a way to make money. It is a risk to your financial security, mental health, relationships, and overall well-being.

Gambling can lead to addiction, overwhelming debt, anxiety, depression, social isolation, broken relationships, and the loss of homes, jobs, and livelihoods. In severe cases, gambling-related harm can contribute to suicidal thoughts and suicide.

The safest choice is not to gamble at all. Never gamble with money you cannot afford to lose.

Gambling is not a way to make money. It is a risk to your financial security, mental health, relationships, and overall well-being.

Gambling can lead to addiction, overwhelming debt, anxiety, depression, social isolation, broken relationships, and the loss of homes, jobs, and livelihoods. In severe cases, gambling-related harm can contribute to suicidal thoughts and suicide.

Never gamble with money you cannot afford to lose.

**The safest choice is not to gamble at all.**

### The Illusion of Winning

Casino games are carefully designed to make gambling feel more rewarding than it actually is.

Frequent small wins, exciting animations, near misses, and occasional large payouts create the impression that winning is achievable and that continuing to play might be worthwhile.

Even getting your original bet back can feel like a victory, despite earning nothing. Large advertised jackpots draw attention away from how unlikely they are.

A high RTP does not mean a game is safe or profitable. The longer and more frequently you gamble, the more money you risk losing. Over many bets, the casino's mathematical advantage works against you.

**Every game is designed to keep you playing, not to make you rich.**

### The Casino Has the Advantage

This slot game has a theoretical Return to Player (RTP) of approximately 99.5%. This does not mean you will get 99.5% of your money back.

The casino has a mathematical advantage over the player. While individual players may win, every game is designed to generate a profit for the casino over a sufficiently large number of bets.

Even a seemingly small house edge does not make gambling safe. You can lose your entire balance in a short period of time.

**Never chase losses.**
**Never borrow money to gamble.** 
**Never believe that a winning streak is guaranteed.**
**Never believe that previous losses make future wins more likely.**

### Gambling Addiction Is a Serious Health Risk

Gambling addiction can develop gradually, sometimes without the affected person recognizing it. What begins as entertainment can turn into compulsive behavior with devastating consequences for individuals and their families.

If you or someone you know is struggling with gambling, seek professional support.

Free gambling addiction information and support in Germany:

[Check dein Spiel](https://www.check-dein-spiel.de/) – Gambling Addiction Prevention and Support

**You do not need to lose everything before asking for help.**

## The House Always Wins — The Mathematics Behind Casino Games
Casino games are mathematically designed to favor the house. Through carefully calculated probabilities and payout structures, casinos ensure that every bet generates a small expected profit for the operator.

While individual players may win, the mathematics work against them in the long run. The more bets are placed, the more reliably the casino's statistical advantage emerges. The house doesn't need to win every game. It only needs you to keep playing.

This is demonstrated by example through this project. The concrete mathematics are layed out below.
The implemented game aims to be as fair and rewarding as possible to trick players into betting and demonstrate that the house wins regardless.

### Slot layout and random-symbol assumptions

Each round creates a 3-by-3 grid containing nine independently selected symbols. Every position has the same six possible symbols, and each symbol has probability `1/6` of appearing in each position:

- `CHERRY`
- `LEMON`
- `ORANGE`
- `BELL`
- `DIAMOND`
- `SEVEN`

Symbols are selected independently for all nine positions. Repeated symbols are allowed; the game does not draw from a deck and does not remove a symbol after it appears.

There are therefore `6^9 = 10,077,696` equally likely complete slot layouts.

The six symbols are assigned to three symbol groups:

| Symbol group | Symbols | Number of symbols | Probability that the centre belongs to the group |
|---|---|---:|---:|
| `FRUITS` | `CHERRY`, `LEMON`, `ORANGE` | 3 | 3/6 = 50% |
| `BELL_DIAMOND` | `BELL`, `DIAMOND` | 2 | 2/6 = 33.333333% |
| `SEVEN` | `SEVEN` | 1 | 1/6 = 16.666667% |

All six individual symbols remain equally likely. The groups only determine whether a line is considered a winning line and which payout category is used.

### Winning lines and winning condition

Only four lines are evaluated. Every line passes through the centre position:

1. Middle horizontal line
2. Middle vertical line
3. Top-left to bottom-right diagonal
4. Top-right to bottom-left diagonal

A line wins when all three symbols on that line belong to the same symbol group. The three symbols do not need to be identical. For example, `CHERRY`, `LEMON`, and `ORANGE` form a winning `FRUITS` line.

The centre symbol is part of every evaluated line. Consequently, all winning lines in a round must match the group of the centre symbol. The four lines use four disjoint pairs of outer positions, so their match events are independent once the centre symbol is fixed.

A round is a **winning round** when at least one of the four lines wins. A round with no winning line is `ZERO_LINES` and loses the full bet.

### Deriving the probability of a winning line

Let `s` be the number of individual symbols in the group of the centre symbol. Each of the two outer positions on a line has probability `s/6` of belonging to that same group. Therefore, the probability that a particular line wins, given the centre group, is:

```text
q = (s / 6) * (s / 6) = (s / 6)^2
```

This gives:

| Centre symbol group | Group size (`s`) | Probability that one particular line wins (`q`) |
|---|---:|---:|
| `FRUITS` | 3 | (3/6)^2 = 1/4 = 25% |
| `BELL_DIAMOND` | 2 | (2/6)^2 = 1/9 = 11.111111% |
| `SEVEN` | 1 | (1/6)^2 = 1/36 = 2.777778% |

Given the centre group, the number of winning lines `k` follows a binomial distribution with four lines:

```text
P(k winning lines | centre group) = C(4, k) * q^k * (1 - q)^(4 - k)
```

The probability of the centre belonging to a group of size `s` is `s/6`. Thus, the joint probability of a particular centre group and exactly `k` winning lines is:

```text
P(centre group, k winning lines)
    = (s / 6) * C(4, k) * q^k * (1 - q)^(4 - k)
```

For exact enumeration, the number of complete layouts with a centre symbol from a group of size `s` and exactly `k` winning lines is:

```text
N(s, k) = s * C(4, k) * (s^2)^k * (36 - s^2)^(4 - k)
```

The total number of layouts is:

```text
6 * 36^4 = 6^9 = 10,077,696
```

### Exact probabilities and payout table

The payout table has one losing category and twelve winning categories. `ZERO_LINES` combines all layouts in which none of the four lines wins, regardless of the centre group.

| Payout rank | Number of layouts | Probability | Total payout |
|---|---:|---:|---:|
| `ZERO_LINES` | 5,192,100 | 51.520705% | 0× |
| `ONE_LINE_FRUITS` | 2,125,764 | 21.093750% | 1.5318× |
| `ONE_LINE_BELL_DIAMOND` | 1,048,576 | 10.404918% | 1.9148× |
| `ONE_LINE_SEVEN` | 171,500 | 1.701778% | 2.2977× |
| `TWO_LINES_FRUITS` | 1,062,882 | 10.546875% | 2.4509× |
| `TWO_LINES_BELL_DIAMOND` | 196,608 | 1.950922% | 3.0636× |
| `TWO_LINES_SEVEN` | 7,350 | 0.072933% | 3.6763× |
| `THREE_LINES_FRUITS` | 236,196 | 2.343750% | 3.9214× |
| `THREE_LINES_BELL_DIAMOND` | 16,384 | 0.162577% | 4.9018× |
| `THREE_LINES_SEVEN` | 140 | 0.001389% | 5.8821× |
| `FOUR_LINES_FRUITS` | 19,683 | 0.195313% | 6.2743× |
| `FOUR_LINES_BELL_DIAMOND` | 512 | 0.005081% | 7.8428× |
| `FOUR_LINES_SEVEN` | 1 | 0.000010% | 9.4114× |
| **Total** | **10,077,696** | **100%** | — |

Percentages are rounded for display. The layout counts are exact, and all probabilities are calculated from those counts. The multipliers shown are rounded to four decimal places.

Total payout includes the original bet. For example, a payout of `1.5318×` returns the original bet plus an additional `0.5318` times the bet. A payout of `0×` loses the full bet.

### How often does the player win?

The probability of receiving at least one winning line is the sum of all twelve non-zero payout categories:

```text
Winning layouts = 4,885,596
Winning-round probability = 4,885,596 / 10,077,696
                        = 48.479295%

Losing layouts = 5,192,100
Losing-round probability = 5,192,100 / 10,077,696
                        = 51.520705%
```

Because every non-zero payout multiplier is greater than `1×`, every winning round produces a theoretical net profit before monetary rounding. There is no break-even payout category in this table.

The distribution by number of winning lines is:

| Number of winning lines | Number of layouts | Probability |
|---:|---:|---:|
| 0 | 5,192,100 | 51.520705% |
| 1 | 3,345,840 | 33.200446% |
| 2 | 1,266,840 | 12.570730% |
| 3 | 252,720 | 2.507716% |
| 4 | 20,196 | 0.200403% |
| **At least 1** | **4,885,596** | **48.479295%** |

Thus, approximately 48.48% of rounds produce a payout and approximately 51.52% lose the full bet. This is close to, but not exactly, the target of a 50% winning-round probability.

### How the payout multipliers are constructed

The payout multipliers are designed to satisfy two ordering rules:

1. For the same number of winning lines, `FRUITS` pays less than `BELL_DIAMOND`, which pays less than `SEVEN`.
2. Any category with more winning lines pays more than every category with fewer winning lines.

To define a simple payout shape before calibrating the RTP, the following relative weights are used:

| Symbol group | Relative group weight |
|---|---:|
| `FRUITS` | 1.00 |
| `BELL_DIAMOND` | 1.25 |
| `SEVEN` | 1.50 |

Each additional winning line multiplies the relative payout weight by `1.60`. For `k >= 1`, the unscaled relative weight is:

```text
relative_weight(group, k)
    = group_weight(group) * 1.60^(k - 1)
```

All relative weights are then multiplied by one common calibration factor so that the theoretical RTP is 99.5%:

```text
calibration_factor = 1.531803735873066
final_multiplier = calibration_factor * relative_weight
```

The `ZERO_LINES` multiplier is always `0×`. The resulting multipliers are rounded to four decimal places for the payout table. This rounding creates a very small difference from an exact 99.5% RTP.

### Return to player (RTP)

RTP is the expected total payout divided by the total amount wagered, expressed as a percentage. It is calculated by multiplying each payout category's probability by its total payout multiplier and adding the results:

```text
RTP = sum(probability of rank * payout multiplier of rank)
```

Using the displayed multipliers rounded to four decimal places:

```text
RTP = 0.995004839310
RTP (percentage) = 99.500484%
```

If the unrounded calibrated multipliers are used, the theoretical RTP is exactly 99.5% by construction. The small difference above is caused only by displaying and using four-decimal multipliers.

### House edge

The house edge is the operator's expected share of the total amount wagered. It is not the percentage of rounds in which the operator wins.

```text
House edge = 100% - RTP
House edge = 100% - 99.500484%
House edge = 0.499516%
```

The payout table therefore targets a house edge of approximately 0.5%. The operator can still lose money over a finite number of rounds, and an individual player can have a profitable session. The house edge describes the long-run mathematical expectation, not a guarantee about any specific session.

### Expected outcomes over many bets

The following values use the displayed four-decimal multipliers and assume that payouts are not rounded to currency units after each individual round:

| Total chips wagered | Expected player payout | Expected operator profit |
|---:|---:|---:|
| 1,000 | 995.00 | 5.00 |
| 100,000 | 99,500.48 | 499.52 |
| 1,000,000 | 995,004.84 | 4,995.16 |

These are mathematical expectations, not guaranteed results. Actual outcomes vary, sometimes substantially, because the number of winning lines and the symbol group determine the payout. The rarest category, `FOUR_LINES_SEVEN`, occurs in exactly 1 of the 10,077,696 possible layouts.


### Why casinos tend to profit in the long run

Because the expected payout is slightly less than the bet, the casino expects to retain about 0.5% of all money wagered. For a 100-chip bet, the expected casino profit is about 0.5 chips. Repeated wagering increases the expected total loss in proportion to the total staked.

The casino does not always win: players can have winning rounds and profitable sessions, and a casino can experience losses over finite periods. The long-run mathematical advantage is not certainty. The rare, very large payouts also create substantial financial risk for an operator with insufficient reserves.