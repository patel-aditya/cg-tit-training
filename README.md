
# 🚀 Capgemini Training – Day 4

## 📚 Problem Index

| No. | Problem Title | Concepts |
|:---:|:---|:---|
| 13 | Exact Change Coin & Note Breakdown | Greedy Algorithm, Arrays |
| 14 | Train Arrival Time with Day Wrap | Arithmetic, Modulo |
| 15 | Parcel Delivery Priority Score | Conditional Statements, Boolean |

---

##  Exact Change Coin & Note Minimum Breakdown

### 📌 Scenario

At Central Metro Vending, customers insert large notes and 
expect exact change using the minimum number of Indian 
currency notes and coins.

A passenger pays Rs 2000 for a ticket costing Rs 637.

### 🎯 Problem Statement

Calculate the total change owed and distribute it using 
the minimum number of available denominations.

### 💰 Available Denominations

| Notes / Coins |
|:---|
| Rs 500 |
| Rs 200 |
| Rs 100 |
| Rs 50 |
| Rs 20 |
| Rs 10 |
| Rs 5 |
| Rs 2 |
| Rs 1 |

### ⚙️ Approach

1. Calculate the change owed.
2. Traverse denominations in descending order.
3. Calculate the count using integer division.
4. Update the remaining amount using modulo.
5. Display denominations having a non-zero count.

### 📥 Sample Input

```text
Paid: Rs 2000
Ticket Fare: Rs 637
```

### 📤 Sample Output

```text
Change Owed: Rs 1363
500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1
```

---

## Train Arrival 24-Hour Time Addition With Day Wrap

### 📌 Scenario

Station announcer Meera calculates a train's arrival 
time by adding its travel duration to the departure 
time using the 24-hour clock format.

The train departs at 22:45 and travels for 195 minutes.

### 🎯 Problem Statement

Calculate the exact arrival time and determine how 
many days later the train arrives.

### ⚙️ Approach

1. Convert the departure time into total minutes.
2. Add the travel duration.
3. Calculate the number of days using integer division.
4. Calculate remaining minutes using modulo.
5. Convert the remaining minutes into HH:MM format.

### 🧮 Formula

| Operation | Formula |
|:---|:---|
| Total Minutes | (Hour × 60) + Minute + Duration |
| Days Ahead | Total Minutes / 1440 |
| Remaining Minutes | Total Minutes % 1440 |
| Arrival Hour | Remaining Minutes / 60 |
| Arrival Minute | Remaining Minutes % 60 |

### 📥 Sample Input

```text
Departure: 22:45
Travel Duration: 195 minutes
```

### 📤 Sample Output

```text
Arrival Time: 02:00 (+1 day)
```

---

## Parcel Delivery Priority Lane Score Assigner

### 📌 Scenario

Before morning dispatch, supervisor Rakesh calculates 
a priority score for each parcel based on its properties 
and delivery distance.

The calculated score determines the parcel's delivery 
urgency.

### 🎯 Problem Statement

Calculate the total priority score of a shipment 
and classify it into the appropriate delivery tier.

### 📊 Priority Scoring Rules

| Condition | Points |
|:---|:---:|
| Fragile | +40 |
| Perishable | +50 |
| Express Delivery | +30 |
| Distance > 200 km | +20 |

### 🚦 Priority Classification

| Priority Score | Delivery Tier |
|:---:|:---|
| Score >= 80 | Tier-1 Urgent |
| Score 40–79 | Tier-2 Fast |
| Score < 40 | Tier-3 Standard |

### ⚙️ Approach

1. Initialize the priority score to zero.
2. Check each parcel property.
3. Add points for every satisfied condition.
4. Check whether the distance exceeds 200 km.
5. Classify the parcel based on the final score.

### 📥 Sample Input

```text
Fragile: Yes
Perishable: No
Express: Yes
Distance: 250 km
```

### 📤 Sample Output

```text
Priority Score: 90 | Tier: Tier-1 Urgent
```

---

## 🛠️ Technologies Used

- Java
- Java Scanner
- Arrays
- Conditional Statements
- Arithmetic Operators
- Greedy Algorithm

---