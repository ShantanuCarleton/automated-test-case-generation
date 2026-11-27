# Category-partition design

## Quadratic (`Quadratic.solveQuadratic(a, b, c)`)

### 1. Parameters and environment
- a, b, c (double): coefficients of a(x*x) + bx + c = 0
- Output: the printed roots or an exception
- Environment: floating-point precision

### 2. Categories and choices
| Block ID | Parameter | Characteristic | Block | Condition | Constraint | Value |
|---|---|---|---|---|---|---|
| B1 | a | sign | positive | a > 0 | - | 5 |
| B2 | a | sign | negative | a < 0 | - | -5 | 
| B3 | a | sign | zero | a == 0 | [error] | 0 |
| B4 | b | sign | positive | b > 0 | - | 2 |
| B5 | b | sign | negative | b < 0 | - | -2 |
| B6 | b | sign | zero | b == 0 | [property ZeroB] | 0 |
| B7 | c | sign | positive | c > 0 | - | 4 |
| B8 | c | sign | negative | c < 0 | - | -4 |
| B9 | c | sign | zero | c == 0 | [property ZeroC] | 0 |
| B10 | a | size | small | 0 < abs(a) < 0.01 | - | 0.0000005 |
| B11 | a | size | normal | 0.01 <= abs(a) <= 1000 | - | 50 | 
| B12 | a | size | large  | abs(a) > 1000 | - | 5000000 |
| B13 | b | size | small  | 0 < abs(b) < 0.01 | [if !ZeroB] | 0.0000002 |
| B14 | b | size | normal | 0.01 <= abs(b) <= 1000 | [if !ZeroB] | 20 |
| B15 | b | size | large  | abs(b) > 1000 | [if !ZeroB] | 2000000 |
| B16 | c | size | small  | 0 < abs(c) < 0.01 | [if !ZeroC] | 0.0000004 |
| B17 | c | size | normal | 0.01 <= abs(c) <= 1000 | [if !ZeroC] | 40 |
| B18 | c | size | large  | abs(c) > 1000 | [if !ZeroC] | 4000000 |
| B19 | a | Numeric type | whole number | a % 1 == 0 | - | 5 |
| B20 | a | Numeric type | fraction | a % 1 != 0 | - | 5.5 | 
| B21 | b | Numeric type | whole number | b % 1 == 0 | - | 2 |
| B22 | b | Numeric type | fraction | b % 1 != 0 | - | 2.2 |
| B23 | c | Numeric type | whole number | c % 1 == 0 | - | 4 |
| B24 | c | Numeric type | fraction | c % 1 != 0 | - | 4.4 |
| B25 | a | Special values | finite | !isNaN(a) && !isinfinite(a) | - | 5 |
| B26 | a | Special values | NaN | Double.isNaN(a) | [error] | Double.NaN |
| B27 | a | Special values | Positive Infinity | a == Double.POSITIVE_INFINITY | [single] | Double.POSITIVE_INFINITY | 
| B28 | a | Special values | Negative Infinity | a == Double.NEGATIVE_INFINITY | [single] | Double.NEGATIVE_INFINITY |
| B29 | b | Special values | finite | !isNaN(b) && !isinfinite(b) | - | 2 |
| B30 | b | Special values | NaN | Double.isNaN(b) | [error] | Double.NaN |
| B31 | b | Special values | Positive Infinity | b == Double.POSITIVE_INFINITY | [single] | Double.POSITIVE_INFINITY |
| B32 | b | Special values | Negative Infinity | b == Double.NEGATIVE_INFINITY | [single] | Double.NEGATIVE_INFINITY |
| B33 | c | Special values | finite | !isNaN(c) && !isinfinite(c) | - | 4 |
| B34 | c | Special values | NaN | Double.isNaN(c) | [error] | Double.NaN |
| B35 | c | Special values | Positive Infinity | c == Double.POSITIVE_INFINITY | [single] | Double.POSITIVE_INFINITY |
| B36 | c | Special values | Negative Infinity | c == Double.NEGATIVE_INFINITY | [single] | Double.NEGATIVE_INFINITY |
| B37 | (a, b, c) | discriminant | positive | b\*b - 4*a*c > 0 | - | 1, 0, -5 |
| B38 | (a, b, c) | discriminant | negative | b\*b - 4*a*c < 0 | [property DiscNeg] | 1, 0, 5 |
| B39 | (a, b, c) | discriminant | zero | b\*b - 4*a*c == 0 | - | 1, 2, 1 |
| B40 | (a, b, c) | precision of b*b−4ac | 4ac tiny next to b*b | b\*b - 4\*a\*c == b\*b| [single] | 1e-10, 1e8, 1 |
| B41 | (a, b, c) | precision of b*b−4ac | 4ac significant next to b*b | b\*b - 4\*a\*c != b\*b | - | 1, 5, 6 |
| B42 | (a, b, c) | complex real part | zero | -b/2a comes to 0 | [if DiscNeg and ZeroB] | 1, 0, 5 |
| B43 | (a, b, c) | complex real part | non-zero | -b/2a does not come to 0 | [if DiscNeg and !ZeroB] | -1, 2, -3 |
| B44 | (a, b, c) | complex imaginary part | exactly 1 | comes to 1 | [if DiscNeg] | 1, 0, 1 |
| B45 | (a, b, c) | complex imaginary part | other | sqrt(-disc)/(2a) does not come to 1 | [if DiscNeg] | 1, 0, 5 |

### 3. Test frames

### 4. Test cases
| Frame | Inputs | Expected output |
|---|---|---|

## DateHelper (scope A: conversion methods)

### 1. Parameters and environment

### 2. Categories and choices
| Parameter / environment | Category | Choices | Constraint |
|---|---|---|---|

### 3. Test frames

### 4. Test cases
| Frame | Inputs | Expected output |
|---|---|---|
