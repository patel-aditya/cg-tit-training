# CG TIT Training

## Scenario-Based Problems

### Smart Thermostat Seasonal Energy Mode Selector

At GreenTower Offices, the facility panel selects an AC mode from the season (`S` = Summer, `W` = Winter) and room temperature (°C).

**Mode rules**

| Season | Temperature Range | Mode |
| --- | --- | --- |
| Summer (`S`) | Above 28°C | High Cool |
| Summer (`S`) | 23°C to 28°C (inclusive) | Eco Cool |
| Summer (`S`) | Below 23°C | Fan Only |
| Winter (`W`) | Below 16°C | High Heat |
| Winter (`W`) | 16°C to 22°C (inclusive) | Eco Heat |
| Winter (`W`) | Above 22°C | Fan Only |

**Sample input**

```text
Season: S | Room Temperature: 26°C
```

**Sample output**

```text
Season: Summer | Temp: 26 C -> Mode: Eco Cool
```

---

### Combined Access Rights Checker (View, Edit, Delete)

At ArchiveVault, numeric masks encode independent permissions in a single integer.

**Permission flags**

| Bit position | Left-shift weight | Access right |
| --- | ---: | --- |
| 0 | 1 | View |
| 1 | 2 | Edit |
| 2 | 4 | Delete |

Use a left-shifted mask for each right. Combine the required masks with addition or a bitwise union, and test each right with a bitwise AND-style presence check. A non-zero result means the right is active; zero means it is absent.

**Sample input**

```text
Permission Code: 5
```

**Sample output**

```text
Code 5 -> View: Yes | Edit: No | Delete: Yes
```

---

### University Ending Score and Honors Standing Converter

At Meridian Institute, calculate the overall percentage from three subjects (out of 100 each), convert it to a 10-point score (`percentage / 10.0`), and evaluate the standing in priority order.

**Evaluation rules**

1. If any subject mark is below 40, print `Fail`.
2. If the score is at least 8.5 and every subject mark is at least 50, print `First Division with Distinction`.
3. If the score is at least 6.0, print `First Division`.
4. If the score is at least 4.0, print `Pass`.
5. Otherwise, print `Fail`.

**Sample input**

```text
Marks: 92, 88, 90
```

**Sample output**

```text
Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
```

---

### Water Supply Meter Tiered Commercial Bill

At CityWater, monthly consumption (kL) is billed progressively across slabs, then adjusted for rebates or levies.

**Consumption slabs**

| Consumption slab | Rate |
| --- | ---: |
| First 20 kL | Rs 15/kL |
| Next 30 kL (21-50) | Rs 28/kL |
| Above 50 kL | Rs 42/kL |

**Adjustments**

- If usage is below 15 kL, subtract a rebate of Rs 100.
- If usage is above 60 kL, add a levy equal to 12% of the usage charge.

**Sample input**

```text
Usage: 65 kL
```

**Sample output**

```text
Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40
```
