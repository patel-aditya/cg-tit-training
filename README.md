# cg-tit-training

Java conditional statements, logical operators, and bitwise practice problems.

---

## Table of Contents
- [1. Three-Factor Loan Approval Risk Tier Screener](#1-three-factor-loan-approval-risk-tier-screener)
- [2. Quadratic Equation Roots Nature and Value Finder](#2-quadratic-equation-roots-nature-and-value-finder)
- [3. Hotel Room Tariff With Season, Weekend & Breakfast Rules](#3-hotel-room-tariff-with-season-weekend--breakfast-rules)
- [4. Warehouse Four-Corner Overlap Rectangle Checker](#4-warehouse-four-corner-overlap-rectangle-checker)
- [9. Smart Thermostat Seasonal Energy Mode Selector](#9-smart-thermostat-seasonal-energy-mode-selector)
- [10. Combined Access Rights Checker (View, Edit, Delete)](#10-combined-access-rights-checker-view-edit-delete)
- [11. University Ending Score & Honors Standing Converter](#11-university-ending-score--honors-standing-converter)
- [12. Water Supply Meter Tiered Commercial Bill](#12-water-supply-meter-tiered-commercial-bill)

---

## 1. Three-Factor Loan Approval Risk Tier Screener
- **Scenario:** At ApexCredit Bank, credit officers review credit score (0–900), annual income, and monthly debt-to-income percentage.
  - Score < 600 → `Rejected`
  - Score ≥ 750 and debt ≤ 40% → `Approved (Prime 9.0%)`
  - Score 600–749, debt ≤ 35%, and income ≥ Rs 400000 → `Approved (Standard 11.5%)`
  - Otherwise → `Manual Review`
- **Sample Input:** Score `780`, Income `Rs 900000`, Debt Ratio `32%`
- **Sample Output:** `Loan Decision: Approved (Prime 9.0%)`

## 2. Quadratic Equation Roots Nature and Value Finder
- **Scenario:** Classify roots of $ax^2 + bx + c = 0$ using discriminant $D = b^2 - 4ac$ (with $a \neq 0$).
- **Sample Input:** `a = 1, b = -5, c = 6`
- **Sample Output:** `Discriminant: 1.00 | Nature: Two Real Roots` / `Root 1: 3.00 | Root 2: 2.00`

## 3. Hotel Room Tariff With Season, Weekend & Breakfast Rules
- **Scenario:** LakeView Resort nightly base rates (`S` = Rs 2500, `D` = Rs 4000, `U` = Rs 7000), 25% peak uplift on base, Rs 500/night weekend fee, and Rs 350/night breakfast fee.
- **Sample Input:** Room `'D'`, 3 nights, Peak: Yes, Weekend: Yes, Breakfast: Yes
- **Sample Output:** `Nightly Rate : Rs 5850.00` | `3-Night Total: Rs 17550.00`

## 4. Warehouse Four-Corner Overlap Rectangle Checker
- **Scenario:** Check if two axis-aligned rectangles overlap and compute overlap area using `min`/`max` bounds.
- **Sample Input:** Zone 1 `(0,0)` to `(5,5)` | Zone 2 `(3,3)` to `(8,8)`
- **Sample Output:** `Zones Overlap: Yes | Overlap Area: 4 sq.m`

---

## 9. Smart Thermostat Seasonal Energy Mode Selector
At GreenTower Offices, the facility panel selects an AC mode from the season (`S` = Summer, `W` = Winter) and room temperature (°C).

| Season | Temperature Range | Mode |
|---|---|---|
| Summer (`S`) | > 28°C | High Cool |
| Summer (`S`) | 23°C – 28°C (inclusive) | Eco Cool |
| Summer (`S`) | < 23°C | Fan Only |
| Winter (`W`) | < 16°C | High Heat |
| Winter (`W`) | 16°C – 22°C (inclusive) | Eco Heat |
| Winter (`W`) | > 22°C | Fan Only |

- **Sample Input:** Season `S`, Room Temp `26 C`
- **Sample Output:** `Season: Summer | Temp: 26 C -> Mode: Eco Cool`

---

## 10. Combined Access Rights Checker (View, Edit, Delete)
At ArchiveVault, numeric masks encode independent permissions in a single integer.

| Bit Position | Left-Shift Weight | Access Right |
|---|---|---|
| 0 | 1 | View |
| 1 | 2 | Edit |
| 2 | 4 | Delete |

### Left Shift (`<<`) Approach (Conceptual — No Code)
1. **Treat permissions as bit slots:** Instead of memorizing raw numbers, assign each right to a distinct bit index (`0` for View, `1` for Edit, `2` for Delete).
2. **Generate flag masks by shifting `1` left:** Shifting `1` by a permission's bit index produces its power-of-two mask (`1` for View, `2` for Edit, `4` for Delete). This guarantees non-overlapping flags that scale cleanly if more rights are added later.
3. **Combine rights by addition or bit-union:** Combining rights merges their individual masks into one code (for example, View + Delete = `5`).
4. **Test each right independently by masking:** Compare the given permission code against each shifted flag mask using a bitwise AND-style presence check. A non-zero result means that slot is active (`Yes`); zero means it is absent (`No`).

- **Sample Input:** Permission Code `5`
- **Sample Output:** `Code 5 -> View: Yes | Edit: No | Delete: Yes`

---

## 11. University Ending Score & Honors Standing Converter
At Meridian Institute, compute overall percentage from three subjects (out of 100 each), convert to a 10-point score (`percentage / 10.0`), and evaluate standing in priority order:

1. **Subject Floor:** Any mark < 40 → `Fail`.
2. **Score Bands:**
   - Score ≥ 8.5 **and** every subject ≥ 50 → `First Division with Distinction`
   - Score ≥ 6.0 → `First Division`
   - Score ≥ 4.0 → `Pass`
   - Score < 4.0 → `Fail`

- **Sample Input:** Marks `92, 88, 90`
- **Sample Output:** `Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction`

---

## 12. Water Supply Meter Tiered Commercial Bill
At CityWater, monthly consumption (kL) is billed progressively across slabs, then adjusted for rebates or levies.

| Consumption Slab | Rate |
|---|---|
| First 20 kL | Rs 15/kL |
| Next 30 kL (21–50) | Rs 28/kL |
| Above 50 kL | Rs 42/kL |

- **Adjustments:**
  - Usage < 15 kL → **Rebate:** Subtract Rs 100.
  - Usage > 60 kL → **Levy:** Add 12% of the usage charge.
- **Sample Input:** Usage `65 kL`
- **Sample Output:** `Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40`
