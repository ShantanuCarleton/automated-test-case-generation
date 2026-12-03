AI use: the table layout and the notes were drafted with Claude. 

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
| B40 | (a, b, c) | precision of b*b−4ac | 4ac tiny next to b*b | 4ac is negligible beside b*b| [single] | 1e-10, 1e8, 1 |
| B41 | (a, b, c) | precision of b*b−4ac | 4ac significant next to b*b | 4ac is large enough to change b*b | - | 1, 5, 6 |
| B42 | (a, b, c) | complex real part | zero | -b/2a comes to 0 | [if DiscNeg and ZeroB] | 1, 0, 5 |
| B43 | (a, b, c) | complex real part | non-zero | -b/2a does not come to 0 | [if DiscNeg and !ZeroB] | -1, 2, -3 |


### 3. Test frames

**Criterion:** Base Choice (BCC). 

**Base frame (happy path - two distinct real roots from ordinary coefficients):**
 B1 · B11 · B19 · B25 (a) · B4 · B14 · B21 · B29 (b) · B7 · B17 · B23 · B33 (c) · B37 · B41
 values (1, 5, 6)

| Frame | Varied block | Blocks |
|---|---|---|
| F1 | (base) | B1·B11·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 |
| F2 | B1 - B2 | B2·B11·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 | 
| F3 | B11 - B10 | B1·B10·B20·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 |
| F4 | B11 - B12 | B1·B12·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 |
| F5 | B19 - B20 | B1·B11·B20·B25·B4·B14·B21·B29·B7·B17·B23·B33·B37·B41 |
| F6 | B4 - B5 | B1·B11·B19·B25·B5·B14·B21·B29·B7·B17·B23·B33·B37·B41 | 
| F7 | B4 - B6 | B1·B11·B19·B25·B6·B21·B29·B8·B17·B23·B33·B37·B41 | 
| F8 | B14 - B13 | B1·B11·B19·B25·B13·B22·B29·B7·B16·B24·B33·B37·B41 |
| F9 | B14 - B15 | B1·B11·B19·B25·B4·B15·B21·B29·B7·B17·B23·B33·B37·B41 |
| F10 | B21 - B22 | B1·B11·B19·B25·B4·B14·B22·B29·B7·B17·B23·B33·B37·B41 |
| F11 | B7 - B8 | B1·B11·B19·B25·B4·B14·B21·B29·B8·B17·B23·B33·B37·B41 | 
| F12 | B7 - B9 | B1·B11·B19·B25·B4·B14·B21·B29·B9·B33·B37·B40 |
| F13 | B17 - B16 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B16·B24·B33·B37·B41 |
| F14 | B17 - B18 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B18·B23·B33·B37·B41 |
| F15 | B23 - B24 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B17·B24·B33·B37·B41 |
| F16 | B37 - B38 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B38·B41·B43 |
| F17 | B37 - B39 | B1·B11·B19·B25·B4·B14·B21·B29·B7·B17·B23·B33·B39·B41 |
| F18 | B43 - B42 | B1·B11·B19·B25·B6·B21·B29·B7·B17·B23·B33·B38·B41·B42 |


#### F12: c = 0 cannot be combined with any discriminant block
 
When c is zero, 4 * a * c is exactly zero, so the discriminant is b*b - 0, which is exactly b*b. The guard checks discriminant == b*b and throws before the sign of the discriminant is ever looked at.

#### Uncombined blocks
 
Blocks marked [error] or [single] are not mixed with blocks from other characteristics. Each one gives a single test, with the other two coefficients left at ordinary base values.
 
| Case | Block | Values (a, b, c) | Marked |
|---|---|---|---|
| E1 | B3 | 0, 2, 3 | [error] |
| E2 | B26 | NaN, 5, 6 | [error] |
| E3 | B30 | 1, NaN, 6 | [error] |
| E4 | B34 | 1, 5, NaN | [error] |
| S1 | B27 | +Infinity, 5, 6 | [single] |
| S2 | B28 | -Infinity, 5, 6 | [single] |
| S3 | B31 | 1, +Infinity, 6 | [single] |
| S4 | B32 | 1, -Infinity, 6 | [single] |
| S5 | B35 | 1, 5, +Infinity | [single] |
| S6 | B36 | 1, 5, -Infinity | [single] |
| S7 | B40 | 1e-10, 1e8, 1 | [single] |

### 4. Test cases
| Frame | a | b | c | D | Expected output |
|---|---|---|---|---|---|
| F1 | 1 | 5 | 6 | 1 | x1 = -3 / x2 = -2 |
| F2 | -1 | 5 | 6 | 49 | x1 = 6 / x2 = -1 |
| F3 | 0.005 | 5 | 800 | 9 | x1 = -800 / x2 = -200 |
| F4 | 2000 | 600 | 40 | 40000 | x1 = -0.2 / x2 = -0.1 |
| F5 | 0.5 | 5 | 8 | 9 | x1 = -8 / x2 = -2 |
| F6 | 1 | -5 | 6 | 1 | x1 = 3 / x2 = 2 |
| F7 | 1 | 0 | -4 | 16 | x1 = 2 / x2 = -2 |
| F8 | 1 | 0.003 | 0.000002 | 1e-6 | x1 = -0.002 / x2 = -0.001 |
| F9 | 1000 | 2000 | 750 | 1000000 | x1 = -1.5 / x2 = -0.5 |
| F10 | 1 | 5.5 | 6 | 6.25 | x1 = -4 / x2 = -1.5 |
| F11 | 1 | 5 | -6 | 49 | x1 = -6 / x2 = 1 |
| F12 | 1 | 5 | 0 | 25 | x1 = -5 / x2 = 0 |
| F13 | 1 | 5 | 0.009996 | 24.960016 | x1 = -4.998 / x2 = -0.002 |
| F14 | 1 | 200 | 7500 | 10000 | x1 = -150 / x2 = -50 |
| F15 | 1 | 5 | 5.25 | 4 | x1 = -3.5 / x2 = -1.5 |
| F16 | 1 | 2 | 5 | -16 | x1 = -1 + 2i / x2 = -1 - 2i |
| F17 | 1 | 4 | 4 | 0 | x1 = -2 (one line only) |
| F18 | 1 | 0 | 4 | -16 | x1 = 2i / x2 = -2i |




## DateHelper (convert)

parseDate(input, sourceFormat) | getDesiredFormat(targetFormat, timestamp)

### 1. Parameters and environment
- input, sourceFormat, targetFormat
- Output: formatted date
- Environment: default timezone and default locale

### 2. Categories and choices
| Block ID | Parameter | Characteristic | Block | Condition | Constraint |
|---|---|---|---|---|---|
| D1 | input | C1 presence | null | input == null | [error] |
| D2 | input | C1 presence | empty | input.isEmpty() | [error] |
| D3 | input | C1 presence | non-empty | input.length() > 0 | - |
| D4 | input | C2 match to source format | matches the pattern | text has the pattern's separators and field order | - |
| D5 | input | C2 match to source format | does not match | separators or field order differ | [error] |
| D6 | input | C3 date validity | valid ordinary date | a real date, not 29 February | - |
| D7 | input | C3 date validity | valid leap day | 29 February in a leap year | - |
| D8 | input | C3 date validity | day out of range | day exceeds the days in that month | - |
| D9 | input | C3 date validity | month out of range | month above 12 | - |
| D10 | sourceFormat | C4 format kind | date, numeric month, 4-digit year | e.g. dd/MM/yyyy | - |
| D11 | sourceFormat | C4 format kind | date, numeric month, 2-digit year | e.g. dd/MM/yy | - |
| D12 | sourceFormat | C4 format kind | date, month name | e.g. dd-MMM-yyyy | - |
| D13 | sourceFormat | C4 format kind | date and time | e.g. dd/MM/yyyy, hh:mma | - |
| D14 | (source, target) | C5 target relative to source | same format | target equals source | - |
| D15 | (source, target) | C5 target relative to source | different, same fields | both carry a date, written differently | - |
| D16 | (source, target) | C5 target relative to source | target drops the time | source has a time, target does not | - |
| D17 | (source, target) | C5 target relative to source | target adds a time | target has a time, source does not | - |

### 3. Test frames

**Criterion:** Base Choice (BCC). 

**Base choice blocks** - the brief's own example, DD/MM/YYYY to YYYY-MM-DD:
> D3 · D4 · D6 · D10 · D15

| Frame | Varied block | Blocks |
|---|---|---|
| F1 | none (base) | D3·D4·D6·D10·D15 |
| F2 | D6 - D7 | D3·D4·D7·D10·D15 |
| F3 | D6 - D8 | D3·D4·D8·D10·D15 |
| F4 | D6 - D9 | D3·D4·D9·D10·D15 |
| F5 | D10 - D11 | D3·D4·D6·D11·D15 |
| F6 | D10 - D12 | D3·D4·D6·D12·D15 |
| F7 | D10 - D13 | D3·D4·D6·D13·D15 |
| F8 | D15 - D14 | D3·D4·D6·D10·D14 |
| F9 | D15 - D16 | D3·D4·D6·D13·D16 |
| F10 | D15 - D17 | D3·D4·D6·D10·D17 |

### 4. Test cases
| Frame | input | sourceFormat | targetFormat | Expected output |
|---|---|---|---|---|
| F1 | 15/01/2020 | S_DDMMYYYY | D_YYYYMMDD | 2020-01-15 |
| F2 | 29/02/2020 | S_DDMMYYYY | D_YYYYMMDD | 2020-02-29 |
| F3 | 32/01/2020 | S_DDMMYYYY | D_YYYYMMDD | rejected - January has 31 days |
| F4 | 15/13/2020 | S_DDMMYYYY | D_YYYYMMDD | rejected - there is no month 13 |
| F5 | 15/01/20 | S_DDMMyy | D_YYYYMMDD | 2020-01-15 |
| F6 | 15-Jan.-2020 | D_DDMMYYYY_N | D_YYYYMMDD | 2020-01-15 |
| F7 | 15/01/2020, 02:30p.m. | S_DDMMYYYYHHMMA | D_YYYYMMDDHHMMA | 2020-01-15, 02:30p.m. |
| F8 | 15/01/2020 | S_DDMMYYYY | S_DDMMYYYY | 15/01/2020 |
| F9 | 15/01/2020, 02:30p.m. | S_DDMMYYYYHHMMA | S_DDMMYYYY | 15/01/2020 |
| F10 | 15/01/2020 | S_DDMMYYYY | S_DDMMYYYYHHMMA | 15/01/2020, 12:00a.m. |
| E1 | null | S_DDMMYYYY | D_YYYYMMDD | rejected - no input |
| E2 | "" | S_DDMMYYYY | D_YYYYMMDD | rejected - no input |
| E3 | 15-01-2020 | S_DDMMYYYY | D_YYYYMMDD | rejected - dashes against a slash pattern |



## DateHelper (gap between two dates)

Covers `getDaysBetweenTwoDate`, `getHoursBetweenTwoDate` and
`getMinutesBetweenTwoDates`.

### 1. Parameters and environment
- Input: old, newDate, dateFormats
- Output: a count of whole units, or null
- Environment: default timezone and locale (America/Toronto, en_CA)

**Sign convention.** The specification does not say which way round the
difference is taken. This model assumes `old - new`, so the base case is negative.

**Daylight saving.** The pinned timezone observes daylight saving, so a
calendar day is not always 24 hours. That is a property of the environment, not
of the program.

### 2. Categories and choices
| Block ID | Parameter | Characteristic | Block | Constraint |
|---|---|---|---|---|
| G1 | old | parseability | parseable | - |
| G2 | old | parseability | null | [error] |
| G3 | old | parseability | does not match the format | [error] |
| G4 | newDate | parseability | parseable | - |
| G5 | newDate | parseability | null | [error] |
| G6 | newDate | parseability | does not match the format | [error] |
| G7 | (old, newDate) | ordering | old is the later of the two | - |
| G8 | (old, newDate) | ordering | both are the same instant | - |
| G9 | (old, newDate) | ordering | old is the earlier of the two | - |
| G10 | (old, newDate) | size of the gap, ignoring sign | several whole units | - |
| G11 | (old, newDate) | size of the gap, ignoring sign | exactly one unit | - |
| G12 | (old, newDate) | size of the gap, ignoring sign | less than one unit | - |
| G13 | dateFormats | format kind | date only | - |
| G14 | dateFormats | format kind | date and time | - |
| G15 | (old, newDate) | daylight saving | the gap does not cross a change | - |
| G16 | (old, newDate) | daylight saving | the gap crosses a change | [single] |
| G17 | method | unit requested | days | - |
| G18 | method | unit requested | hours | - |
| G19 | method | unit requested | minutes | - |

### 3. Test frames

**Criterion:** Base Choice (BCC).

**Base choice blocks** - two dates nine days apart, written date-only, asking for days:
> G1 · G4 · G9 · G10 · G13 · G15 · G17

| Frame | Varied block | Blocks |
|---|---|---|
| H1 | none (base) | G1·G4·G9·G10·G13·G15·G17 |
| H2 | G9 - G8 | G1·G4·G8·G12·G13·G15·G17 |
| H3 | G9 - G7 | G1·G4·G7·G10·G13·G15·G17 |
| H4 | G10 - G11 | G1·G4·G9·G11·G13·G15·G17 |
| H5 | G10 - G12 | G1·G4·G9·G12·G14·G15·G17 |
| H6 | G13 - G14 | G1·G4·G9·G10·G14·G15·G17 |
| H7 | G17 - G18 | G1·G4·G9·G10·G13·G15·G18 |
| H8 | G17 - G19 | G1·G4·G9·G10·G13·G15·G19 |


#### Uncombined blocks
| Case | Block | Marked |
|---|---|---|
| S1 | G16 | [single] |
| E1 | G2 | [error] |
| E2 | G3 | [error] |
| E3 | G5 | [error] |
| E4 | G6 | [error] |

### 4. Test cases
| Case | old | newDate | format | method | Expected |
|---|---|---|---|---|---|
| H1 | 01/01/2020 | 10/01/2020 | S_DDMMYYYY | days | -9 |
| H2 | 01/01/2020 | 01/01/2020 | S_DDMMYYYY | days | 0 |
| H3 | 10/01/2020 | 01/01/2020 | S_DDMMYYYY | days | 9 |
| H4 | 01/01/2020 | 02/01/2020 | S_DDMMYYYY | days | -1 |
| H5 | 01/01/2020, 12:00p.m. | 01/01/2020, 06:00p.m. | S_DDMMYYYYHHMMA | days | 0 |
| H6 | 01/01/2020, 12:00p.m. | 10/01/2020, 12:00p.m. | S_DDMMYYYYHHMMA | days | -9 |
| H7 | 01/01/2020 | 10/01/2020 | S_DDMMYYYY | hours | -216 |
| H8 | 01/01/2020 | 10/01/2020 | S_DDMMYYYY | minutes | -12960 |
| S1 | 08/03/2020 | 09/03/2020 | S_DDMMYYYY | days | -1 |
| E1 | null | 10/01/2020 | S_DDMMYYYY | days | rejected |
| E2 | 01-01-2020 | 10/01/2020 | S_DDMMYYYY | days | rejected |
| E3 | 01/01/2020 | null | S_DDMMYYYY | days | rejected |
| E4 | 01/01/2020 | 10-01-2020 | S_DDMMYYYY | days | rejected |

Where the numbers come from: nine days between 1 and 10 January; one day between
1 and 2 January; six hours is less than a day so it truncates to zero; 9 x 24 =
216 hours; 216 x 60 = 12960 minutes. S1 spans 8 March 2020, when the clocks go
forward in Toronto, so those two calendar days are 23 hours apart.