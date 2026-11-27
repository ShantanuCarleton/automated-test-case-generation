# Category-partition design

## Quadratic (`Quadratic.solveQuadratic(a, b, c)`, `Quadratic.validateInput(String)`)

### 1. Parameters and environment
- a, b, c (double): coefficients of ax² + bx + c = 0
- Output: the printed roots or an exception
- Environment: floating-point precision

### 2. Categories and choices
| Parameter | Characteristic | Block | Condition | Constraint | Value |
|---|---|---|---|---|---|
| a | sign | positive | a > 0 | - | 5 |
| a | sign | negative | a < 0 | - | -5 | 
| a | sign | zero | a == 0 | [error] |
| b | sign | positive | b > 0 | - | 2 |
| b | sign | negative | b < 0 | - | -2 |
| b | sign | zero | b == 0 | - | 0 |
| c | sign | positive | c > 0 | - | 4 |
| c | sign | negative | c < 0 | - | -4 |
| c | sign | zero | c == 0 | [error] | 0 |
| a | size | small | 0 < abs(a) < 0.01 | - | 0.0000005 |
| a | size | normal | 0.01 <= abs(a) <= 1000 | - | 50 | 
| a | size | large  | abs(a) > 1000 | - | 5000000 |
| b | size | small  | 0 < abs(b) < 0.01 | - | 0.0000002 |
| b | size | normal | 0.01 <= abs(b) <= 1000 | - | 20 |
| b | size | large  | abs(b) > 1000 | - | 2000000 |
| c | size | small  | 0 < abs(c) < 0.01 | - | 0.0000004 |
| c | size | normal | 0.01 <= abs(c) <= 1000 | - | 40 |
| c | size | large  | abs(c) > 1000 | - | 4000000 |
| a | Numeric type | whole number | a % 1 == 0 | - | 5 |
| a | Numeric type | fraction | a % 1 != 0 | - | 5.5 | 
| b | Numeric type | whole number | b % 1 == 0 | - | 2 |
| b | Numeric type | fraction | b % 1 != 0 | - | 2.2 |
| c | Numeric type | whole number | c % 1 == 0 | - | 4 |
| c | Numeric type | fraction | c % 1 != 0 | - | 4.4 |
| a | Special values | NaN | Double.isNaN(a) | - | Double.NaN |
| a | Special values | Positive Infinity | a == Double.POSITIVE_INFINITY | - | Double.POSITIVE_INFINITY | 
| a | Special values | Negative Infinity | a == Double.NEGATIVE_INFINITY | - | Double.NEGATIVE_INFINITY |
| b | Special values | NaN | Double.isNaN(a) | - | Double.NaN |
| b | Special values | Positive Infinity | a == Double.POSITIVE_INFINITY | - | Double.POSITIVE_INFINITY |
| b | Special values | Negative Infinity | a == Double.NEGATIVE_INFINITY | - | Double.NEGATIVE_INFINITY |
| c | Special values | NaN | Double.isNaN(a) | - | Double.NaN |
| c | Special values | Positive Infinity | a == Double.POSITIVE_INFINITY | - | Double.POSITIVE_INFINITY |
| c | Special values | Negative Infinity | a == Double.NEGATIVE_INFINITY | - | Double.NEGATIVE_INFINITY |
| (a, b, c) | sign | positive | b*b - 4*a*c > 0 | - | 1, 0, -5 |
| (a, b, c) | sign | negative | b*b - 4*a*c < 0 | - | 1, 0, 5 |
| (a, b, c) | sign | zero | b*b - 4*a*c == 0 | - | 1, 2, 1 |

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
