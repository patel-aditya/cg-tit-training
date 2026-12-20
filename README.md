# CG TIT Training

## Scenario-Based Problems

### Three-Factor Loan Approval Risk Tier Screener

At ApexCredit Bank, credit officers review an applicant's credit score, annual income, and monthly debt-to-income ratio before quoting an interest rate.

**Approval rules**

| Condition | Decision |
| --- | --- |
| Credit score below 600 | Rejected |
| Credit score 750 or higher and debt ratio at most 40% | Approved (Prime 9.0%) |
| Credit score from 600 to 749, debt ratio at most 35%, and annual income at least Rs 400,000 | Approved (Standard 11.5%) |
| Any other combination | Manual Review |

Check rejection first, then Prime approval, then Standard approval. If none applies, send the application for manual review.

**Sample input**

```text
Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
```

**Sample output**

```text
Loan Decision: Approved (Prime 9.0%)
```

---

### Quadratic Equation Roots: Nature and Values

Engineering tutor Kabir checks quadratic equations of the form `ax² + bx + c = 0`, where `a` is not zero. The discriminant identifies the nature of the roots.

**Rules**

- Calculate the discriminant: `D = b² - 4ac`.
- If `D > 0`, print the two real roots.
- If `D = 0`, print the single repeated real root.
- If `D < 0`, print `Complex (No Real Roots)`.
- Calculate real roots using `(-b ± √D) / (2a)`.
- Display the discriminant and real root values to two decimal places.

**Sample input**

```text
Coefficients: a = 1, b = -5, c = 6
```

**Sample output**

```text
Discriminant: 1.00 | Nature: Two Real Roots
Root 1: 3.00 | Root 2: 2.00
```

---

### Hotel Room Tariff: Season, Weekend, and Breakfast

At LakeView Resort, calculate the total charge for a multi-night stay based on the room type, season, weekend nights, and optional breakfast.

**Nightly base rates**

| Room type | Base rate |
| --- | ---: |
| Standard (`S`) | Rs 2,500 |
| Deluxe (`D`) | Rs 4,000 |
| Suite (`U`) | Rs 7,000 |

Add a 25% uplift to the base rate for peak season. Add Rs 500 per night for a weekend and Rs 350 per night for breakfast. Multiply the resulting nightly rate by the number of nights.

**Sample input**

```text
Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
```

**Sample output**

```text
Nightly Rate : Rs 5850.00
3-Night Total: Rs 17550.00
```

---

### Warehouse Four-Corner Overlap Rectangle Checker

At MegaBay Storage, determine whether two axis-aligned rectangular floor zones overlap and, if they do, calculate their overlapping area.

For rectangles with opposite corners `(x1, y1)` to `(x2, y2)` and `(x3, y3)` to `(x4, y4)`, calculate:

- Overlap width: `min(x2, x4) - max(x1, x3)`
- Overlap height: `min(y2, y4) - max(y1, y3)`

The zones overlap only when both the width and height are greater than zero. The overlap area is the width multiplied by the height.

**Sample input**

```text
Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
```

**Sample output**

```text
Zones Overlap: Yes | Overlap Area: 4 sq.m
```
