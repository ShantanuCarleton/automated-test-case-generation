# Automated Test Case Generation

SYSC 5105 Software Validation and Verification, Carleton University, Fall 2026. Project 2.

Name: Shantanu Gumaste, Student Number: 101406103

Three black-box test generation techniques applied to two programs, then measured for branch coverage, mutation score and execution time, and compared. After the first round of measurement the weakest areas were found and a second round of tests was added, so every number in this repository exists in a before and an after version.

| Technique | Criterion | Design |
|---|---|---|
| Category-partition | Base Choice Coverage | [`design/category-partition.md`](design/category-partition.md) |
| Combinatorial | Pair-Wise Coverage | [`design/combinatorial.md`](design/combinatorial.md) |
| Metamorphic | three relations per program | [`design/metamorphic.md`](design/metamorphic.md) |

| Program under test | Source |
|---|---|
| Quadratic equation solver | [`src/main/java/Quadratic.java`](src/main/java/Quadratic.java) |
| Date format conversion | [`src/main/java/com/fastaccess/tfl/helper/DateHelper.java`](src/main/java/com/fastaccess/tfl/helper/DateHelper.java) |

## Links

| Item | Where |
|---|---|
| Report | [report/report.pdf](report/report.pdf) ([source](report/main.tex)) |
| Video | [Google Drive](https://drive.google.com/file/d/1CwhyoUSNihaYecpNrUPNpCBnD_0WG7kL/view?usp=sharing) |
| Evidence and screenshots | [docs/proofs.pdf](docs/proofs.pdf) |
| Raw measurements | [results/](results/) |
| Numbers summary | [results/summary.csv](results/summary.csv) |

## Results

| Program | Technique | Tests | Branch | Mutation |
|---|---|---|---|---|
| Quadratic | category-partition | 27 | 64.7% | 65.0% |
| Quadratic | pairwise | 7 | 55.9% | 60.0% |
| Quadratic | metamorphic | 14 | 58.8% | 58.3% |
| Quadratic | all three combined | 48 | 64.7% | 68.3% |
| Quadratic | after improvement | 63 | **100%** | **96.7%** |
| DateHelper | category-partition | 19 | 0% | 23.7% |
| DateHelper | pairwise | 20 | 0% | 23.7% |
| DateHelper | metamorphic | 15 | 0% | 23.7% |
| DateHelper | all three combined | 54 | 0% | 23.7% |
| DateHelper | after improvement | 56 | **16.7%** | **26.3%** |

DateHelper reads 0% branch coverage under all three techniques because most of its methods contain no branches at all, so a black-box suite has nothing to cover there. This is a property of the program, not a failed measurement. The improvement round reached the one method that does branch, which is why the figure moves off zero.

Timing, test strength and the per-status mutant counts are in [`results/summary.csv`](results/summary.csv). The analysis is in [`results/results.md`](results/results.md).

The three techniques together found seven distinct faults, three in Quadratic and four in DateHelper. Each one is reproduced by a test in a `*FaultTest` class and described in [`results/results.md`](results/results.md).

## What is where

| Path | What it holds |
|---|---|
| [`src/main/java/`](src/main/java/) | the two programs under test, unchanged, plus the Android stubs they need to compile |
| [`src/test/java/`](src/test/java/) | all test classes, flat, because `Quadratic` is in the default package |
| [`design/`](design/) | how each test set was derived, before any code was written |
| [`design/traceability.md`](design/traceability.md) | which test class holds which frame, combination or relation |
| [`scripts/Measure.java`](scripts/Measure.java) | the one script that regenerates every number in [`results/`](results/) |
| [`results/`](results/) | raw JaCoCo, PIT, Surefire and timing output, one folder per cell |
| [`results/results.md`](results/results.md) | what the numbers mean, per technique and per program |
| [`results/figures/`](results/figures/) | the figures used in the report |
| [`pom.xml`](pom.xml) | tool versions, PIT targets, and the default test exclusions |

A cell is one program measured under one technique, for example [`results/quadratic-cp`](results/quadratic-cp). Each cell folder keeps the machine readable output, which is `jacoco.csv`, `jacoco.xml`, `mutations.csv`, `pit-summary.txt`, `timing.csv`, the Surefire XML and the console log.

## Running the tests

Requires JDK 11.

```
./mvnw clean test
```

That runs the tests that pass.

| Excluded by default | Why |
|---|---|
| `*FaultTest` | these hold the tests that fail, because they found real faults in the programs. They are kept so the faults stay reproducible, and excluded so a normal run is green |
| `*EnvironmentTest` | these assert the locale and time zone assumptions rather than testing either program |

To run everything including the failing tests:

```
./mvnw clean test -Pall-tests
```


## Reproducing the numbers

Every number in [`results/summary.csv`](results/summary.csv) comes from one script.

```
java scripts/Measure.java base
```

That measures all ten cells and takes about five minutes.

| Command | What it does |
|---|---|
| `java scripts/Measure.java base` | measures every cell and rewrites `summary.csv` |
| `java scripts/Measure.java base --only "quadratic-cp"` | measures one cell and merges it into the existing `summary.csv` |
| `java scripts/Measure.java base --runs 10` | changes the number of timing repetitions, default 5 |
| `java scripts/Measure.java faults` | runs the `*FaultTest` classes and records which ones fail |


To run everything for a file

```
./mvnw clean test -Dtest=QuadraticPairwiseFaultTest -Pall-tests
```

## How the numbers were measured

| Measurement | Tool | Method |
|---|---|---|
| Branch coverage | JaCoCo | taken from `jacoco.csv`, counting only the rows for the program under test, so test code and the Android stubs are not counted |
| Mutation score | PIT | detected divided by all generated mutants |
| Test strength | PIT | detected divided by mutants that were reached, which is all mutants minus the ones with no coverage |
| Execution time | Surefire | the time Surefire records for each test class, summed over the classes in the cell, repeated 5 times |

Detected follows PIT's own definition rather than killed alone. It counts KILLED, TIMED_OUT, NON_VIABLE, MEMORY_ERROR and RUN_ERROR. Every status is also written to `summary.csv` separately, so a reader can recompute the score under a stricter definition.

The time is read from the `TEST-*.xml` files rather than taken with a stopwatch. Each run is recorded in the cell's `timing.csv`, and the mean, sample standard deviation, minimum and maximum go into `summary.csv`.

## Before and after

The improvement round added tests aimed at the gaps the first round left, mainly code that no test reached at all.

| File | Holds |
|---|---|
| [`results/summary-baseline.csv`](results/summary-baseline.csv) | the three techniques and their combination, before improvement |
| [`results/summary.csv`](results/summary.csv) | the three techniques and their combination, after improvement |

Both files have the same columns, so the before and after tables in the report come from the same script and the same column meanings.

## Boundary and edge cases

These are not a separate technique. They enter through the category-partition model, where each numeric parameter has choices for very small, very large, negative and zero values, and through the error and single frames that cover (a = 0), infinity and NaN. The frames are listed in [`design/category-partition.md`](design/category-partition.md) and traced in [`design/traceability.md`](design/traceability.md).

## Traceability

Each test method is named after the design item it comes from, so "f1_base" is frame F1 and "mr2_c" is the third case of relation MR2. [`design/traceability.md`](design/traceability.md) gives the convention in full and maps every test class to the design section it implements, including the fault classes.

## Tool versions

| Tool | Version | Notes |
|---|---|---|
| JDK | 11 | |
| JUnit | 5.10.2 | Jupiter |
| Maven Surefire | 3.2.5 | |
| JaCoCo | 0.8.11 | Android stubs excluded from the report |
| PIT | 1.15.8 | with pitest-junit5-plugin 1.2.1, default mutators |

PIT mutates `Quadratic` and `DateHelper` only. The four Android dialog callbacks are excluded because the stubs make them unreachable.

The JDK version matters: `DateHelper` formats month abbreviations through `en_CA`, which renders them with a trailing period, as in `Jan.` and `Feb.`. That data changed between JDK versions and broke a test once. `EnvironmentTest` asserts the assumption so the cause is obvious if it happens again.

## A note on the programs

Neither program was written for this project and neither was modified. `DateHelper` comes from an Android application, so [`src/main/java/android/`](src/main/java/android/) holds small stubs that let it compile and run outside Android. The stubs are not under test. [`src/test/java/QuadraticConsole.java`](src/test/java/QuadraticConsole.java) is a test driver rather than a test. `Quadratic.main` is an interactive console program, and the driver feeds it typed lines and captures what it prints so the console path can be tested without changing the program.

## AI use

Files written with AI assistance carry a comment at the top saying so. The report contains the full statement. The input models, test case values, metamorphic relations and the analysis of the results are my own work.