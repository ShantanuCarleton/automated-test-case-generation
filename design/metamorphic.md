AI use: the table layout and the notes were drafted with Claude using my values and reasoning. 

# Quadratic - metamorphic relations

Seeds are reused from the passing category-partition and pairwise cases, so no
new values had to be invented.

| Seed | a, b, c | Roots | Seed output |
|---|---|---|---|
| S1 | 1, 5, 6 | -3, -2 | `x1 = -3` / `x2 = -2` |
| S2 | 1, -5, 6 | 3, 2 | `x1 = 3` / `x2 = 2` |
| S3 | 1, 4, 4 | -2 twice | `x1 = -2` |
| S4 | 1, 2, 5 | -1 +/- 2i | `x1 = -1 + 2i` / `x2 = -1 - 2i` |
| S5 | 1, 0, 4 | +/- 2i | `x1 = 2i` / `x2 = -2i` |
| S6 | 2000, 600, 40 | -0.2, -0.1 | `x1 = -0.2` / `x2 = -0.1` |

## MR1 - scaling by a positive constant

**Rule:** multiply a, b and c by k = 2.
**Why it holds:** k(ax^2 + bx + c) = 0 has the same solutions as ax^2 + bx + c = 0
for any k that is not zero. Multiplying an equation through changes nothing about
its roots.
**Relation:** the follow-up prints exactly what the seed printed.

| Test | Seed | Follow-up |
|---|---|---|
| MR1-a | 1, 5, 6 | 2, 10, 12 |
| MR1-b | 1, -5, 6 | 2, -10, 12 |
| MR1-c | 1, 4, 4 | 2, 8, 8 |
| MR1-d | 1, 2, 5 | 2, 4, 10 |
| MR1-e | 1, 0, 4 | 2, 0, 8 |
| MR1-f | 2000, 600, 40 | 4000, 1200, 80 |

## MR2 - negating every coefficient

**Rule:** multiply a, b and c by -1.
**Why it holds:** this is MR1 with k = -1. Negating an equation does not move its
roots.
**Relation:** the follow-up prints exactly what the seed printed.

| Test | Seed | Follow-up |
|---|---|---|
| MR2-a | 1, 5, 6 | -1, -5, -6 |
| MR2-b | 1, -5, 6 | -1, 5, -6 |
| MR2-c | 1, 4, 4 | -1, -4, -4 |
| MR2-d | 1, 2, 5 | -1, -2, -5 |
| MR2-e | 1, 0, 4 | -1, 0, -4 |
| MR2-f | 2000, 600, 40 | -2000, -600, -40 |

### Why MR1 and MR2 are two relations and not one

With k = 2 the sign of a never changes, so a stays
positive in every follow-up and the output path for a negative a is never
entered. With k = -1 it always does.

A third value, k = 0.5, was tried and dropped. Dividing by two is the same
relation as multiplying by two.

MR2 is the relation that reaches Q-F3. Pairwise found the same fault from a
different direction, through the combination (a negative -discriminant negative).

## MR3 - negating b

**Rule:** replace b with -b, leaving a and c alone.
**Why it holds:** if r is a root of ax^2 + bx + c then -r satisfies
a(-r)^2 + (-b)(-r) + c = ar^2 + br + c = 0. So the roots of the follow-up are the
negatives of the seed's roots.
**Relation:** the follow-up prints the seed's output with every number negated.


Only the real-root seeds are used. For complex roots the two conjugates swap
places under negation, so the relation would hold as an unordered pair but not
position by position, and checking it would need the output taken apart.

| Test | Seed | Follow-up | Expected, from the seed's output |
|---|---|---|---|
| MR3-a | 1, 5, 6 | 1, -5, 6 | `x1 = 3` / `x2 = 2` |
| MR3-b | 1, -5, 6 | 1, 5, 6 | `x1 = -3` / `x2 = -2` |
| MR3-c | 1, 4, 4 | 1, -4, 4 | `x1 = 2` |
| MR3-d | 2000, 600, 40 | 2000, -600, 40 | `x1 = 0.2` / `x2 = 0.1` |


# DateHelper - metamorphic relations

Three relations, each with the condition that makes it valid. Seeds are reused
from the passing category-partition and pairwise cases.

## MR1 - swapping the two dates

**Rule:** call the same method with `old` and `newDate` the other way round.
**Why it holds:** the gap is `old - new`, so exchanging them gives `new - old`,
which is the same magnitude with the opposite sign. Truncation toward zero is
symmetric, it discards the same fraction either way - so the negation survives
the conversion to whole units.
**Relation:** the follow-up answer is the negation of the seed answer.
**Condition:** *the gap must not be zero.* Zero is its own negation, so a seed
whose answer is zero makes the test pass without testing anything. Five of the
eleven pairwise gap tests expect zero and none of them can serve as a seed here.
This is the same blind spot that lets the `return 0L` mutant hide.

| Test | Seed | Follow-up | Unit |
|---|---|---|---|
| MR1-a | (10/01/2020, 01/01/2020) | (01/01/2020, 10/01/2020) | days |
| MR1-b | (10/01/2020, 01/01/2020) | (01/01/2020, 10/01/2020) | hours |
| MR1-c | (10/01/2020, 01/01/2020) | (01/01/2020, 10/01/2020) | minutes |
| MR1-d | (01/01/2020 01:00p.m., 01/01/2020 12:00p.m.) | reversed | hours |

## MR2 - the same gap asked for in a different unit

**Rule:** call two of the three methods on the same pair of dates.
**Why it holds:** an hour is 60 minutes and a day is 24 hours, by definition.
**Relation:** `hours = 24 x days`, and `minutes = 60 x hours`.
**Condition:** *the gap must be a whole number of the larger unit.* Each method
truncates toward zero, so a gap of 30 hours gives 1 day and 30 hours, and
24 x 1 is not 30. Only when nothing is thrown away does the arithmetic line up.

Every seed below is a whole number of days, which makes both forms exact.

| Test | Seed | Relation |
|---|---|---|
| MR2-a | (10/01/2020, 01/01/2020) | hours = 24 x days |
| MR2-b | (10/01/2020, 01/01/2020) | minutes = 60 x hours |
| MR2-c | (02/01/2020, 01/01/2020) | hours = 24 x days |
| MR2-d | (02/01/2020, 01/01/2020) | minutes = 60 x hours |
| MR2-e | (01/01/2020, 10/01/2020) | hours = 24 x days, with a negative gap |
| MR2-f | (01/01/2020, 10/01/2020) | minutes = 60 x hours, with a negative gap |

A caution worth recording: this relation would be **broken by the daylight
saving fault**, because a calendar day across the spring change is 23 hours.
None of these seeds crosses one. A seed spanning 8 March would fail MR2-a, which
is a second route to DateHelper-F3.

## MR3 - converting out and back again

**Rule:** convert a date from format A to format B, then from B back to A.
**Why it holds:** a conversion only re-prints the same instant, so going out and
back should land where it started.
**Relation:** the string that comes back equals the string that went in.
**Condition:** *both formats must carry the same fields.* If B has no time and A
does, the first conversion throws the time away and the second cannot invent it
back. In the model's terms the relation is valid
over block D15, "different, same fields", and not over D16 or D17.

| Test | Seed | A | B |
|---|---|---|---|
| MR3-a | 15/01/2020 | S_DDMMYYYY | D_YYYYMMDD |
| MR3-b | 29/02/2020 | S_DDMMYYYY | D_YYYYMMDD |
| MR3-c | 15-Jan.-2020 | D_DDMMYYYY_N | D_YYYYMMDD |
| MR3-d | 15/01/2020, 02:30p.m. | S_DDMMYYYYHHMMA | D_YYYYMMDDHHMMA |
| MR3-e | 15/01/20 | S_DDMMyy | D_YYYYMMDD |