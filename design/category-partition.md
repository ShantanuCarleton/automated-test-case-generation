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


### 3. Test frames

**Criterion:** Base Choice (BCC). 

**Base frame (happy path - two distinct real roots from ordinary coefficients):**
 B1 · B11 · B19 · B25 (a) · B4 · B14 · B21 · B29 (b) · B7 · B17 · B23 · B33 (c) · B37 · B41
 values `(1, 5, 6)`

| Frame | Varied block | Blocks | Values (a, b, c) | Revision |
|---|---|---|---|---|
| F1 | (base) | B1·B11·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 | `1, 5, 6` | - |
| F2 | B1 - B2 | B2·B11·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 | `-1, 5, 6` | - |
| F3 | B11 - B10 | B1·B10·B20·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 | `0.005, 5, 6` | B19-B20: no whole number lies in (0, 0.01) |
| F4 | B11 - B12 | B1·B12·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 | `5000, 1000, 40` | b, c values raised within their base blocks to keep the discriminant positive |
| F5 | B19 - B20 | B1·B11·B20·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 | `0.5, 5, 6` | - |
| F6 | B4 - B5 | B1·B11·B19·B25·B5·B14·B21·B29·B7·B17·B23·B33·B37·B41 | `1, -5, 6` | - |
| F7 | B4 - B6 | B1·B11·B19·B25·B6·B29·B8·B17·B23·B33·B37·B41 | `1, 0, -6` | B14, B21 drop out [if !ZeroB], B7-B8 because b=0 makes disc = −4ac, so a positive discriminant needs c < 0 |
| F8 | B14 - B13 | B1·B11·B19·B25·B13·B22·B29·B16·B24·B33·B37·B41 | `1, 0.002, 4e-7` | B21-B22 and B23-B24: no whole number is "small". B17-B16: with b² ≈ 4e−6, a positive discriminant requires 4ac < 4e−6, so c must be small |
| F9 | B14 - B15 | B1·B11·B19·B25·B4·B15·B21·B29·B7·B17·B23·B33·B37·B41 | `1, 2000, 6` | - |
| F10 | B21 - B22 | B1·B11·B19·B25·B4·B14·B22·B29·B7·B17·B23·B33·B37·B41 | `1, 5.5, 6` | - |
| F11 | B7 - B8 | B1·B11·B19·B25·B4·B14·B21·B29·B8·B17·B23·B33·B37·B41 | `1, 5, -6` | - |
| F12 | B7 - B9 | B1·B11·B19·B25·B4·B14·B21·B29·B9·B33·B40 | `1, 5, 0` | B17, B23 drop out [if !ZeroC]. No discriminant block is reachable |
| F13 | B17 - B16 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B16·B24·B33·B37·B41 | `1, 5, 0.004` | B23-B24: no whole number is "small" |
| F14 | B17 - B18 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B18·B23·B33·B37·B41 | `1, 200, 4000` | b value raised within B14 to keep the discriminant positive |
| F15 | B23 - B24 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B17·B24·B33·B37·B41 | `1, 5, 5.5` | value chosen so b² > 4ac |
| F16 | B37 - B38 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B38·B41·B43 | `1, 5, 10` | B43 activate: [if DiscNeg] |
| F17 | B37 - B39 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B39·B41 | `1, 4, 4` | - |
| F18 | B43 - B42 | B1·B11·B19·B25·B6·B29·B7·B17·B23·B33·B38·B41·B42 | `1, 0, 5` | B42 is [if DiscNeg and ZeroB], so b must become B6, B14, B21 drop out |


#### F12: c = 0 cannot be combined with any discriminant block
 
When c is zero, `4 * a * c` is exactly zero, so the discriminant is `b*b - 0`, which is exactly `b*b`. The guard checks `discriminant == b*b` and throws before the sign of the discriminant is ever looked at.

#### Uncombined blocks
 
Blocks marked `[error]` or `[single]` are not mixed with blocks from other characteristics. Each one gives a single test, with the other two coefficients left at ordinary base values.
 
| Case | Block | Values (a, b, c) | Marked |
|---|---|---|---|
| E1 | B3 | `0, 2, 3` | [error] |
| E2 | B26 | `NaN, 5, 6` | [error] |
| E3 | B30 | `1, NaN, 6` | [error] |
| E4 | B34 | `1, 5, NaN` | [error] |
| S1 | B27 | `+Infinity, 5, 6` | [single] |
| S2 | B28 | `-Infinity, 5, 6` | [single] |
| S3 | B31 | `1, +Infinity, 6` | [single] |
| S4 | B32 | `1, -Infinity, 6` | [single] |
| S5 | B35 | `1, 5, +Infinity` | [single] |
| S6 | B36 | `1, 5, -Infinity` | [single] |
| S7 | B40 | `1e-10, 1e8, 1` | [single] |

### 4. Test cases
| Frame | Inputs | Expected output |
|---|---|---|


## DateHelper (scope A: conversion methods)

### 1. Parameters and environment

### 2. Categories and choices
| Block ID | Parameter | Characteristic | Block | Condition | Constraint | Value |
|---|---|---|---|---|---|---|
| D1 | input | C1 presence | null | `input == null` | `[error]` | `null` |
| D2 | input | C1 presence | empty | `input.isEmpty()` | `[error]` | `""` |
| D3 | input | C1 presence | non-empty | `input.length() > 0` | `[property Present]` | `"15/01/2020"` |
| D4 | input | C2 structural match | matches pattern exactly | text matches sourceFormat | `[if Present] [property Parses]` | `"15/01/2020"` |
| D5 | input | C2 structural match | matches with trailing junk | pattern matches a prefix, extra chars follow | `[if Present] [property Parses]` | `"15/01/2020XYZ"` |
| D6 | input | C2 structural match | structure disagrees with sourceFormat | separator or field order differs | `[if Present]` | `"15-01-2020"` |
| D7 | input | C2 structural match | not a date at all | no date-like content | `[error]` | `"hello"` |
| D8 | input | C3 field validity | all fields in range | - | `[if Parses and !TimeOnly]` | `"15/01/2020"` |
| D9 | input | C3 field validity | day out of range for month | day > days in that month | `[if Parses and !TimeOnly]` | `"32/01/2020"` |
| D10 | input | C3 field validity | month out of range | month > 12 | `[if Parses and !TimeOnly]` | `"2020-13-45"` |
| D11 | input | C4 calendar-special | ordinary date | not special | `[if Parses and !TimeOnly]` | `"15/01/2020"` |
| D12 | input | C4 calendar-special | leap day, leap year | 29 Feb in a leap year | `[if Parses and !TimeOnly]` | `"29/02/2020"` |
| D13 | input | C4 calendar-special | 29 Feb, non-leap year | 29 Feb in a non-leap year | `[if Parses and !TimeOnly]` | `"29/02/2021"` |
| D14 | input | C4 calendar-special | DST transition day | clocks change that day | `[if Parses and !TimeOnly]` | `"08/03/2026"` |
| D15 | input | C5 year width in text | 2-digit | year written as 2 digits | `[if Parses and !TimeOnly]` | `"15/01/20"` |
| D16 | input | C5 year width in text | 4-digit | year written as 4 digits | `[if Parses and !TimeOnly]` | `"15/01/2020"` |
| D17 | sourceFormat | C6 separator | dash | pattern uses `-` | `[if !TimeOnly]` | `D_DDMMYYYY` |
| D18 | sourceFormat | C6 separator | slash | pattern uses `/` | `[if !TimeOnly]` | `S_DDMMYYYY` |
| D19 | sourceFormat | C7 year field | 2-digit (`yy`) | pattern contains `yy` | `[if !TimeOnly]` | `D_YYMMDD` |
| D20 | sourceFormat | C7 year field | 4-digit (`yyyy`) | pattern contains `yyyy` | `[if !TimeOnly]` | `D_YYYYMMDD` |
| D21 | sourceFormat | C8 month style | numeric (`MM`) | pattern contains `MM` | `[if !TimeOnly]` | `D_YYYYMMDD` |
| D22 | sourceFormat | C8 month style | name (`MMM`) | pattern contains `MMM` | `[if !TimeOnly]` | `D_DDMMYYYY_N` |
| D23 | sourceFormat | C9 field order | year-first | year precedes day | `[if !TimeOnly]` | `D_YYYYMMDD` |
| D24 | sourceFormat | C9 field order | day-first | day precedes year | `[if !TimeOnly]` | `D_DDMMYYYY` |
| D25 | sourceFormat | C10 time component | date only | no time fields | - | `S_DDMMYYYY` |
| D26 | sourceFormat | C10 time component | date + hh:mm + AM/PM | - | - | `S_DDMMYYYYHHMMA` |
| D27 | sourceFormat | C10 time component | date + hh:mm:ss + AM/PM | - | - | `S_DDMMYYYYHHMMSSA` |
| D28 | sourceFormat | C10 time component | time only | no date fields | `[property TimeOnly]` | `HHMMA` |
| D29 | (source, target) | C11 relationship | identical | target == source | `[if Parses]` | `S_DDMMYYYY - S_DDMMYYYY` |
| D30 | (source, target) | C11 relationship | different, same fields | both carry the same field set | `[if Parses]` | `S_DDMMYYYY - D_YYYYMMDD` |
| D31 | (source, target) | C11 relationship | target has fewer fields (lossy) | source has time, target does not | `[if Parses]` | `S_DDMMYYYYHHMMA - S_DDMMYYYY` |
| D32 | (source, target) | C11 relationship | target has more fields (filled) | target has time, source does not | `[if Parses]` | `S_DDMMYYYY - S_DDMMYYYYHHMMA` |

### 3. Test frames

### 4. Test cases
| Frame | Inputs | Expected output |
|---|---|---|
