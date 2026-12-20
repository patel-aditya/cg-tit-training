# cg-tit-training

## Scenario-Based Programming Problems

A collection of practical problems for applying programming fundamentals to everyday calculations. Each problem includes a scenario, requirements, and a sample input and output.

---

## Annual Personal Income Tax Calculator

### Scenario

At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. The progressive tax schedule has four bands, and a 4% health and education cess is charged on the base tax.

Calculate the base tax, cess, total annual tax, and net take-home income for a client earning **Rs 1,400,000.00**.

### Tax Slabs

| Taxable income band | Rate |
| --- | ---: |
| Up to Rs 300,000 | 0% |
| Rs 300,001 to Rs 700,000 | 5% |
| Rs 700,001 to Rs 1,200,000 | 10% |
| Above Rs 1,200,000 | 15% |

### Requirements

- Calculate tax progressively, applying each rate only to the income within its band.
- Add a 4% cess to the calculated base tax.
- Report the base tax, cess, total tax, and net annual take-home income.

### Sample Input

```text
Annual Taxable Income: Rs 1400000.00
```

### Sample Output

```text
Base Tax       : Rs 100000.00
Cess (4%)      : Rs 4000.00
Total Tax      : Rs 104000.00
Net Take-Home  : Rs 1296000.00
```

---

## Freight Cargo Multi-Zone Tariff Calculator

### Scenario

At Continental Haulage, dispatchers price shipments according to their destination zone. Shipments weighing more than 50 kg incur a 10% heavy-load fee. Hazardous cargo incurs a flat Rs 500.00 safety escort surcharge, and priority overnight service multiplies the combined charge by 1.25.

Calculate the full tariff for a **60 kg hazardous shipment** traveling to **Zone E** with priority overnight service.

### Zone Rates

| Zone | Rate per kg |
| --- | ---: |
| N (North) | Rs 12 |
| S (South) | Rs 15 |
| E (East) | Rs 18 |
| W (West) | Rs 14 |

### Requirements

- Multiply the shipment weight by the destination zone's rate.
- If the weight is over 50 kg, add a heavy-load fee equal to 10% of the zone base charge.
- Add Rs 500.00 if the cargo is hazardous.
- If priority overnight service is selected, multiply the combined charge by 1.25.

### Sample Input

```text
Zone: E | Weight: 60 kg | Hazardous: Yes | Priority: Yes
```

### Sample Output

```text
Zone Base Charge  : Rs 1080.00
Heavy Fee (10%)   : Rs 108.00
Hazard Escort Fee : Rs 500.00
Priority Total    : Rs 2110.00
```

---

## Calendar Next-Day Date Calculator

### Scenario

Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks the date of the following day. The calculation must handle months with 30 or 31 days, leap-year February, and the transition from December 31 to January 1 of the next year.

Calculate the next date after **28-02-2024**.

### Requirements

- Account for the correct number of days in each month.
- Treat February as having 29 days in a leap year and 28 days otherwise.
- Advance the year when the date rolls over from December 31.

### Sample Input

```text
Current Date: 28-02-2024
```

### Sample Output

```text
Next Date: 29-02-2024
```

---

## Clock Hand Angle Calculator

### Scenario

At Heritage Clockmakers, apprentice Karan checks analog clocks by calculating the smaller angle between the hour and minute hands. For example, the calculation must account for the hour hand's movement between hour marks.

Calculate the smaller angle between the hands at **3:30**.

### Requirements

- The minute hand moves 6 degrees per minute.
- The hour hand moves 30 degrees per hour plus 0.5 degrees per minute.
- Report the smaller angle, which must be between 0 and 180 degrees.

### Sample Input

```text
Time: 3:30
```

### Sample Output

```text
Smaller Hand Angle at 3:30 -> 75.0 degrees
```
