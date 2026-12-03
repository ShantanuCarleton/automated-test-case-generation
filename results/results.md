# Results

AI use: the table layout and the notes were drafted with Claude.
All figures and findings come from the runs described below, on my own machine.

Numbers from the runs. Each row is one test suite measured on its own.

Commands used for each row:

    ./mvnw test -Dtest=<TestClass>
    ./mvnw test-compile org.pitest:pitest-maven:mutationCoverage "-DtargetTests=<TestClass>" "-DtargetClasses=<Class>"

Each JaCoCo report & PIT report is copied
into its own folder under results/ straight after the run.

Every run starts with `clean`. JaCoCo's agent appends to target/jacoco.exec by
default, so without it the report shows the union of every run since the last
clean rather than the suite being measured. This was caught during the first
category-partition run: the report showed `main` at 28% and `solveQuadratic` at
100% branch, both carried over from earlier runs. After `clean` the same suite
gave 0% and 87%.

## Baseline

| Program | Technique | Tests | Branch coverage | Mutation score | Test strength | Survived | Suite time | Faults found |
|---|---|---|---|---|---|---|---|---|
| Quadratic | Category-partition | 23 | 87% (solveQuadratic)/ 64% (Quadratic class) | 65% (39/60) | 91% | 4 | 0.092s | 2 |
| Quadratic | Pairwise | | | | | | | |
| Quadratic | Metamorphic | | | | | | | |
| Quadratic | All three combined | | | | | | | |
| DateHelper | Category-partition | 19 | n/a method / 0% class | 22% (8/37) | 100% | 0 | 0.081s | 3 |
| DateHelper | Pairwise | | | | | | | |
| DateHelper | Metamorphic | | | | | | | |
| DateHelper | All three combined | | | | | | | |

## Improved

Same rows, after the improvement iteration.

| Program | Technique | Tests | Branch coverage | Mutation score | Test strength | Survived | Suite time | Faults found |
|---|---|---|---|---|---|---|---|---|
| Quadratic | Category-partition | | | | | | | |

### Targets for the improvement iteration
 
1. The two `imaginary.equals("1")` branches in `solveQuadratic`. One test where
   the imaginary part is exactly 1 should take branch coverage to 100%.
2. The two surviving `2*a` mutants. Both complex frames use a = 1, where `2*a`
   and `2/a` are the same. One test with a = 2 should kill both.
3. `main` and `validateInput`, both at 0%, through `QuadraticConsole`.

## Notes on the baseline rows

### Quadratic, category-partition

- 27 test methods, 4 of them disabled because the program never returns for an
  infinite **a** or **c**. 23 ran.
- Branch coverage is 87% for `solveQuadratic`, the method this suite targets,
  and 64% for the whole `Quadratic` class. The class figure is lower because the
  class also holds the command-line entry point, which is out of scope here:
  `main` and `validateInput` are both at 0% instruction and 0% branch. They are
  covered through `QuadraticConsole` in the improvement iteration.
- 17 of the 60 mutations are in code this suite never reaches, which is the
  same **main** and **validateInput**. Test strength (killed divided by covered)
  is the figure that describes the suite itself.
- The two branches `solveQuadratic` misses are the two `imaginary.equals("1")`
  tests, which only run when the imaginary part is exactly 1 so that the
  coefficient is left out and the root prints as `i`. No frame in this suite
  produces that, because the block describing it was dropped from the model as
  implementation-derived: nothing in the specification distinguishes `i` from
  `2i`. Adding one test for it in the improvement iteration is expected to take
  the method to 100%.


### Surviving mutants

| Location | Mutation | Why it survived |
|---|---|---|
| `solveQuadratic` line 38 | `2*a` to `2/a` | Both complex frames use a = 1, and 2*1 equals 2/1 |
| `solveQuadratic` line 39 | `2*a` to `2/a` | Same |
| `sqrtByNewton` | double division to multiplication | Reached only indirectly |
| `sqrtByNewton` | changed conditional boundary | Reached only indirectly |

The first two follow from applying Base Choice as the criterion defines it: all
non-varied blocks stay at their base value, and the base `a` is 1. One test with
`a = 2` in the complex branch is expected to kill both.


### Faults found

| Case | Expected | Program produced |
|---|---|---|
| F12 | `x1 = -5` / `x2 = 0` | throws NotEnoughPrecisionException |
| F8 | `x1 = -0.002` / `x2 = -0.001` | `x1 = -0.002000000000000006` / `x2 = -9.99999999999997E-4` |

Both are in `QuadraticCategoryPartitionFaultTest`, which is excluded from the
measured run and from PIT so the suite stays green.