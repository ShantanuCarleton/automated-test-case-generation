# Traceability

Every test method is named after the design item it comes from. The part of the name before the first underscore is the ID, and the rest is a short description.

| Test method | Traces to |
|---|---|
| `f1_base` | frame F1 in `category-partition.md` |
| `p7` | combination P7 in `combinatorial.md` |
| `mr2_c` | third case of relation MR2 in `metamorphic.md` |

The ID is unique inside its class, not across the project. `Q1` means one thing in the conversion pairwise set and another in the gap pairwise set, and both programs have an `MR1`.

Tests that expose a fault live in a separate `*FaultTest` class so the normal suite stays green.

## Quadratic

| Test class | Technique | IDs | Design |
|---|---|---|---|
| `QuadraticCategoryPartitionTest` | category-partition | E1-E4, F1-F7, F9-F11, F13-F18, S1-S7 | `category-partition.md` - Quadratic |
| `QuadraticCategoryPartitionFaultTest` | category-partition | F8, F12 | same |
| `QuadraticPairwiseTest` | pairwise | P1, P5-P9, P11 | `combinatorial.md` - Quadratic |
| `QuadraticPairwiseFaultTest` | pairwise | P2, P3, P4, P10 | same |
| `QuadraticMetamorphicTest` | metamorphic | MR1 a-f, MR2 a-c and f, MR3 a-d | `metamorphic.md` - Quadratic |
| `QuadraticMetamorphicFaultTest` | metamorphic | MR2 d, MR2 e | same |
| `QuadraticImprovementTest` | improvement | I1, I2, V1-V6 | `improvement.md` |
| `QuadraticConsoleTest` | improvement | C1-C7 | `improvement.md` |

## DateHelper

| Test class | Technique | IDs | Design |
|---|---|---|---|
| `DateHelperCategoryPartitionTest` | category-partition | E1, F1, F2, F5-F10 | `category-partition.md` - DateHelper (convert) |
| `DateHelperCategoryPartitionFaultTest` | category-partition | E2, E3, F3, F4 | same |
| `DateHelperBetweenDatesCategoryPartitionTest` | category-partition | E1, E3, H1-H8 | `category-partition.md` - DateHelper (gap) |
| `DateHelperBetweenDatesCategoryPartitionFaultTest` | category-partition | E2, E4, S1 | same |
| `DateHelperConversionPairwiseTest` | pairwise | Q1-Q6, Q12, Q13, Q15 | `combinatorial.md` - Scope A (conversion) |
| `DateHelperConversionPairwiseFaultTest` | pairwise | Q7-Q11, Q14, Q16-Q18 | same |
| `DateHelperGapPairwiseTest` | pairwise | Q1-Q11 | `combinatorial.md` - Scope B (gap) |
| `DateHelperMetamorphicTest` | metamorphic | MR1 a-d, MR2 a-f, MR3 a-e | `metamorphic.md` - DateHelper |
| `DateHelperImprovementTest` | improvement | A1, A3 | `improvement.md` |
| `DateHelperImprovementFaultTest` | improvement | A2, A4 | `improvement.md` |