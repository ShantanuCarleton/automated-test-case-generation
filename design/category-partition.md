# Category-partition design

## Quadratic (`Quadratic.solveQuadratic(a, b, c)`, `Quadratic.validateInput(String)`)

### 1. Parameters and environment
- a, b, c (double): coefficients of ax² + bx + c = 0
- Output: the printed roots or an exception
- Environment: floating-point precision

### 2. Categories and choices
| Parameter | Characteristic | Block | Constraint | Why it matters (line → behaviour) |
|---|---|---|---|---|
| a | sign | positive | | base choice |
| | | negative | |  |
| | | zero | [error] | line 32: discriminant = b², throws NotEnoughPrecisionException |
| b | sign | positive | | base choice |
| | | negative | |  |
| | | zero |  |  |
| c | sign | positive | | base choice |
| | | negative | |  |
| | | zero | [error] | line 32: discriminant = b², throws NotEnoughPrecisionException |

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
