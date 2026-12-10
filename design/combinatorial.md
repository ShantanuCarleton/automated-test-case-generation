AI use: the table layout and the notes were drafted with Claude.

## Quadratic - pairwise (combinatorial)

### 1. Criterion

Pair-wise coverage: every pair of blocks taken from two
different characteristics appears in at least one test.

### 2. Characteristics used

The model has ten characteristics that can be combined. PWC is applied to four
of them:

| | Characteristic | Blocks |
|---|---|---|
| A | sign of a | positive, negative |
| B | sign of b | positive, negative, zero |
| C | sign of c | positive, negative, zero |
| D | discriminant | positive, negative, zero |

Size and numeric type are left out on purpose. Pairing is only worth doing where
the characteristics interact, and those two do not: any size of a works with any
sign of b. The three signs and the discriminant do interact, because
the discriminant is b^2 - 4ac and is therefore decided by the three coefficients.

### 3. How many pairs there are

Four characteristics give six pairs of characteristics. Counting the
combinations each pair can actually take:

| Pair | Feasible combinations |
|---|---|
| sign a x sign b | 2 x 3 = 6 |
| sign a x sign c | 2 x 3 = 6 |
| sign a x discriminant | 2 x 3 = 6 |
| sign b x sign c | 3 x 3 = 9 |
| sign b x discriminant | 3 x 3 = 9 |
| sign c x discriminant | 3 x 3 = 9, less 1 = 8 |
| | **44** |

Only one pair is impossible: c = 0 with a negative discriminant. When c is zero
the discriminant is b^2 - 0, which is b^2, and a square is never negative.

Whole combinations are a different matter. Of the 2 x 3 x 3 x 3 = 54, only 26
can occur, because the discriminant is not free once the three signs are fixed:

- c = 0 makes the discriminant b^2, which is never negative.
- a and c of opposite signs make -4ac positive, so the discriminant is positive
  whatever b is.
- b = 0 makes the discriminant -4ac, whose sign is fixed by a and c.

### 4. The pairwise set

Chosen from the 26 feasible combinations: start with none, then
repeatedly add whichever combination covers the most pairs not yet covered, and
stop when all 44 are covered. That takes eleven tests.

| Test | sign a | sign b | sign c | discriminant |
|---|---|---|---|---|
| P1 | + | + | + | + |
| P2 | + | 0 | 0 | 0 |
| P3 | - | + | - | - |
| P4 | - | - | 0 | + |
| P5 | + | - | + | - |
| P6 | + | 0 | - | + |
| P7 | - | - | - | 0 |
| P8 | - | 0 | + | + |
| P9 | + | + | + | 0 |
| P10 | + | + | 0 | + |
| P11 | + | 0 | + | - |

### 5. Test cases

Values are chosen root-first, the same rule as the base-choice suite: pick the
roots, then b = -a(r1 + r2) and c = a x r1 x r2. Every root is therefore a whole
number.

The same rule covers the complex cases. For roots p + qi and p - qi the sum is
2p and the product is p^2 + q^2, so b = -2ap and c = a(p^2 + q^2). P3 wants a
negative, a negative discriminant and c negative: taking a = -1 and the roots
1 + 2i and 1 - 2i gives b = -2(-1)(1) = 2 and c = -1(1 + 4) = -5.

| Test | a | b | c | Roots | Expected output |
|---|---|---|---|---|---|
| P1 | 1 | 5 | 6 | -3, -2 | x1 = -3 / x2 = -2 |
| P2 | 1 | 0 | 0 | 0 | x1 = 0 |
| P3 | -1 | 2 | -5 | 1 +/- 2i | x1 = 1 + 2i / x2 = 1 - 2i |
| P4 | -1 | -5 | 0 | -5, 0 | x1 = -5 / x2 = 0 |
| P5 | 1 | -2 | 5 | 1 +/- 2i | x1 = 1 + 2i / x2 = 1 - 2i |
| P6 | 1 | 0 | -4 | 2, -2 | x1 = 2 / x2 = -2 |
| P7 | -1 | -6 | -9 | -3 twice | x1 = -3 |
| P8 | -1 | 0 | 4 | -2, 2 | x1 = -2 / x2 = 2 |
| P9 | 1 | 4 | 4 | -2 twice | x1 = -2 |
| P10 | 1 | 5 | 0 | -5, 0 | x1 = -5 / x2 = 0 |
| P11 | 1 | 0 | 4 | +/- 2i | x1 = 2i / x2 = -2i |

**Split:** P1, P5, P6, P7, P8, P9 and P11 pass and are measured. P2, P3, P4 and
P10 fail and go in the fault class.

### 6. What pairwise found that base choice did not

P3 and P5 are the same equation. Multiplying every coefficient by -1 leaves the
roots unchanged, so -x^2 + 2x - 5 = 0 and x^2 - 2x + 5 = 0 both have the roots
1 + 2i and 1 - 2i. The program agrees for P5 and prints

    x1 = 1 + 2i
    x2 = 1 - 2i

but for P3 it prints

    x1 = 1 + -2i
    x2 = 1 - -2i

This is a third fault. The base-choice suite could not find it: both of its
complex frames, F16 and F18, use a = 1, and the problem only shows up when a is
negative. It is also the likely reason that two of the four mutants surviving the
base-choice mutation run change 2*a, which has no effect while a is 1.



# DateHelper - pairwise (combinatorial)

Criterion: pair-wise coverage. Every pair of blocks from
two different characteristics appears in at least one test. The characteristics
and blocks are the ones in design/category-partition.md, only the combination
rule changes, which is what makes the comparison with base choice fair.

Blocks marked [error] in that model are left out here. They are never combined
with anything, so they have no pairs to cover.

## Scope A - conversion

### Characteristics in play
| | Characteristic | Blocks |
|---|---|---|
| V | date validity | ordinary, leap day, day out of range, month out of range |
| S | source format kind | numeric 4-digit year, numeric 2-digit year, month name, date and time |
| T | target relative to source | same, different same fields, drops the time, adds a time |

C1 (presence) and C2 (match to source format) each have only one block that is
not [error], so they are fixed at "non-empty" and "matches" throughout.

### How many pairs
| Pair | Feasible |
|---|---|
| V x S | 15 |
| V x T | 16 |
| S x T | 12 |
| | **43** |

Four combinations of V x S and four of S x T cannot occur:

- A month out of range cannot be written with a month *name*. There is no
  thirteenth month to name, so month-out-of-range and the month-name format
  never meet.
- "Drops the time" needs a source that has one, so it only pairs with the date
  and time format.
- "Adds a time" needs a source that has none, so it never pairs with the date
  and time format.

### The set
Chosen from the 45 feasible combinations: repeatedly add whichever
covers the most pairs not yet covered.

| Test | validity | source format | target |
|---|---|---|---|
| Q1 | ordinary | numeric 4-digit | same |
| Q2 | ordinary | numeric 2-digit | different, same fields |
| Q3 | ordinary | month name | adds a time |
| Q4 | ordinary | date and time | drops the time |
| Q5 | leap day | numeric 4-digit | different, same fields |
| Q6 | leap day | numeric 2-digit | same |
| Q7 | day out of range | numeric 4-digit | adds a time |
| Q8 | day out of range | month name | same |
| Q9 | day out of range | date and time | different, same fields |
| Q10 | month out of range | numeric 2-digit | adds a time |
| Q11 | month out of range | date and time | same |
| Q12 | leap day | month name | different, same fields |
| Q13 | leap day | date and time | drops the time |
| Q14 | month out of range | numeric 4-digit | different, same fields |
| Q15 | leap day | numeric 4-digit | adds a time |
| Q16 | day out of range | numeric 2-digit | same |
| Q17 | day out of range | date and time | drops the time |
| Q18 | month out of range | date and time | drops the time |

### Test cases
Every input is 15 January 2020, 29 February 2020, a 32nd of January or a
thirteenth month, written in whichever format the row calls for. A time of
02:30p.m. is used wherever the source format carries one. A target that adds a
time gets midnight, because the source supplies no time to carry over.

| Test | input | source | target | Expected |
|---|---|---|---|---|
| Q1 | 15/01/2020 | S_DDMMYYYY | S_DDMMYYYY | 15/01/2020 |
| Q2 | 15/01/20 | S_DDMMyy | D_YYYYMMDD | 2020-01-15 |
| Q3 | 15-Jan.-2020 | D_DDMMYYYY_N | D_DDMMYYYYHHMMA_N | 15-Jan.-2020, 12:00a.m. |
| Q4 | 15/01/2020, 02:30p.m. | S_DDMMYYYYHHMMA | S_DDMMYYYY | 15/01/2020 |
| Q5 | 29/02/2020 | S_DDMMYYYY | D_YYYYMMDD | 2020-02-29 |
| Q6 | 29/02/20 | S_DDMMyy | S_DDMMyy | 29/02/20 |
| Q7 | 32/01/2020 | S_DDMMYYYY | S_DDMMYYYYHHMMA | rejected |
| Q8 | 32-Jan.-2020 | D_DDMMYYYY_N | D_DDMMYYYY_N | rejected |
| Q9 | 32/01/2020, 02:30p.m. | S_DDMMYYYYHHMMA | D_YYYYMMDDHHMMA | rejected |
| Q10 | 15/13/20 | S_DDMMyy | S_DDMMyyHHMMA | rejected |
| Q11 | 15/13/2020, 02:30p.m. | S_DDMMYYYYHHMMA | S_DDMMYYYYHHMMA | rejected |
| Q12 | 29-Feb.-2020 | D_DDMMYYYY_N | D_YYYYMMDD | 2020-02-29 |
| Q13 | 29/02/2020, 02:30p.m. | S_DDMMYYYYHHMMA | S_DDMMYYYY | 29/02/2020 |
| Q14 | 15/13/2020 | S_DDMMYYYY | D_YYYYMMDD | rejected |
| Q15 | 29/02/2020 | S_DDMMYYYY | S_DDMMYYYYHHMMA | 29/02/2020, 12:00a.m. |
| Q16 | 32/01/20 | S_DDMMyy | S_DDMMyy | rejected |
| Q17 | 32/01/2020, 02:30p.m. | S_DDMMYYYYHHMMA | S_DDMMYYYY | rejected |
| Q18 | 15/13/2020, 02:30p.m. | S_DDMMYYYYHHMMA | S_DDMMYYYY | rejected |

## Scope B - gap between two dates

### Characteristics in play
| | Characteristic | Blocks |
|---|---|---|
| O | ordering | old is later, same instant, old is earlier |
| Z | size of the gap, ignoring sign | several whole units, exactly one unit, less than one unit |
| F | format kind | date only, date and time |
| U | unit requested | days, hours, minutes |

Parseability of both dates is fixed at "parseable", and the daylight saving
characteristic at "does not cross a change", the other blocks of those three are
[error] or [single].

### How many pairs
| Pair | Feasible |
|---|---|
| O x Z | 7 |
| O x F | 6 |
| O x U | 9 |
| Z x F | 6 |
| Z x U | 9 |
| F x U | 6 |
| | **43** |

The impossible combinations all come from what a format can express:

- Two dates at the same instant have a gap of zero, which is less than one unit
  whatever the unit. "Same instant" never pairs with several units or exactly one.
- A date-only format can only express gaps that are whole days, so a gap of less
  than one unit in such a format must be zero, and exactly one hour or one
  minute cannot be written at all.
- The finest resolution either format offers is one minute, so a gap of less than
  one minute must also be zero.

### The set
Eleven tests, chosen the same way.

| Test | ordering | gap size | format | unit |
|---|---|---|---|---|
| Q1 | old later | several | date only | days |
| Q2 | old later | exactly one | date and time | hours |
| Q3 | same instant | less than one | date only | hours |
| Q4 | old earlier | several | date and time | minutes |
| Q5 | same instant | less than one | date and time | days |
| Q6 | old earlier | exactly one | date only | days |
| Q7 | same instant | less than one | date only | minutes |
| Q8 | old later | exactly one | date and time | minutes |
| Q9 | old earlier | several | date only | hours |
| Q10 | old later | less than one | date and time | days |
| Q11 | old earlier | less than one | date and time | days |

### Test cases
Sign follows the convention declared in the category-partition model: the value
is (old - new).

| Test | old | newDate | format | method | Expected |
|---|---|---|---|---|---|
| Q1 | 10/01/2020 | 01/01/2020 | S_DDMMYYYY | days | 9 |
| Q2 | 01/01/2020, 01:00p.m. | 01/01/2020, 12:00p.m. | S_DDMMYYYYHHMMA | hours | 1 |
| Q3 | 01/01/2020 | 01/01/2020 | S_DDMMYYYY | hours | 0 |
| Q4 | 01/01/2020, 12:00p.m. | 01/01/2020, 12:05p.m. | S_DDMMYYYYHHMMA | minutes | -5 |
| Q5 | 01/01/2020, 12:00p.m. | 01/01/2020, 12:00p.m. | S_DDMMYYYYHHMMA | days | 0 |
| Q6 | 01/01/2020 | 02/01/2020 | S_DDMMYYYY | days | -1 |
| Q7 | 01/01/2020 | 01/01/2020 | S_DDMMYYYY | minutes | 0 |
| Q8 | 01/01/2020, 12:01p.m. | 01/01/2020, 12:00p.m. | S_DDMMYYYYHHMMA | minutes | 1 |
| Q9 | 01/01/2020 | 10/01/2020 | S_DDMMYYYY | hours | -216 |
| Q10 | 01/01/2020, 08:00p.m. | 01/01/2020, 12:00a.m. | S_DDMMYYYYHHMMA | days | 0 |
| Q11 | 01/01/2020, 12:00a.m. | 01/01/2020, 08:00p.m. | S_DDMMYYYYHHMMA | days | 0 |

Where the numbers come from: nine days between 1 and 10 January, and 9 x 24 =
216 hours. Q10 and Q11 are a twenty-hour gap, which is most of a day but not a
complete one, both expect zero, so together they also show whether the count is
truncated or rounded, since rounding would give one.