AI use: the table layout and the notes were drafted with Claude.
All figures, explanations and findings come from the runs described below, on my own machine. 

# Improvement iteration

The baseline suites already kill nearly everything they reach: 2 of 60 mutants survive the combined run, and both are plausibly equivalent. There is almost no headroom in detection. All of it is in reach and 17 Quadratic mutants and 29 DateHelper mutants are never executed by any test.

These four targets were found by reading the coverage and mutation reports, not the specification. That is why they are here and not in the category-partition model, which is black-box (Lect-07 slide 51). The improvement iteration is legitimately white-box.

| Target | Test | What it addresses |
|---|---|---|
| The two imaginary.equals("1") branches | I1, (1, 0, 1) | solveQuadratic branch coverage, 87% -> 100% |
| Complex roots with a magnitude other than 1 | I2, (2, -4, 10) | lines 38 and 39, equivalent whenever a^2 = 1 |
| main and validateInput, both at 0% | C1-C7 | the 17 Quadratic mutants with no coverage |
| parseAnyDate | A1-A4 | DateHelper branch coverage off 0%, and the bulk of its uncovered mutants |
| The five removed println mutants | C7 | main's prompts, 88.3% -> 96.7% |

The first pass reached 100% branch coverage and 88.3% mutation, with five survivors and all removed println calls in main. The console tests checked what the conversation produced but not that it happened. C7 asserts the program introduces itself and prompts for each value, which took it to 96.7%.

C1-C7 assert the conversation rather than the arithmetic, which the other suites already cover exhaustively. C6 asserts that main reports the solver's refusal rather than crashing on it, the refusal itself is fault Q-F2, recorded separately.


The two mutants in sqrtByNewton are deliberately not targeted. Both are plausibly equivalent and one changes Newton's initial guess, which converges to the same root regardless, the other changes < to <= in a stopping test that differs only when the gap is exactly ERROR. No input was found that distinguishes either, so no test can kill them.

## What the improvement iteration found

Targeting parseAnyDate for coverage turned up a fault the three baseline techniques could not have found, because none of them reaches the method at all: it takes one argument, so pairwise has nothing to combine, and nothing in the specification of date conversion points at it.

DH-F4: the last format that parses wins. See results.md for the detail.