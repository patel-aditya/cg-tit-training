
# Day 5 – Java Programming Practice

## Topics Covered

- Spiral Matrix Traversal
- Matrix Rotation
- Saddle Point in Matrix
- Pascal's Triangle
- Kadane's Algorithm

---

## 1. Spiral Clockwise 3x3 Warehouse Shelf Walk

### Scenario

Inside a 3-by-3 square shelf grid, inventory drone Zippy inspects every bin along a clockwise inward spiral:

- Top row: Left to right
- Right column: Top to bottom
- Bottom row: Right to left
- Left column: Bottom to top
- Finally, the center cell

### Problem Requirement

Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.

### Approach

1. Initialize top, bottom, left, and right boundaries.
2. Traverse the top row and increment `top`.
3. Traverse the right column and decrement `right`.
4. Traverse the bottom row and decrement `bottom`.
5. Traverse the left column and increment `left`.
6. Repeat until all elements are visited, checking boundaries before each traversal.

### Sample Input

```text
1 2 3
4 5 6
7 8 9
```

### Sample Output

```text
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

### Complexity Analysis

- Time Complexity: O(m × n)
- Auxiliary Space Complexity: O(1), excluding output storage.

---

## 2. Grid 90-Degree Clockwise Floor Plan Rotator

### Scenario

Architect Diya rotates a 3-by-3 floor-plan grid exactly 90 degrees clockwise so that the top entrance faces right.

### Problem Requirement

Rotate a 3-by-3 square matrix 90 degrees clockwise in place and print the rotated rows.

### Approach

1. Transpose the matrix by swapping its rows and columns.
2. Reverse every row from left to right.
3. Display the rotated matrix.

### Sample Input

```text
1 2 3
4 5 6
7 8 9
```

### Sample Output

```text
Rotated 90 Clockwise:

7 4 1
8 5 2
9 6 3
```

### Complexity Analysis

- Time Complexity: O(n²)
- Auxiliary Space Complexity: O(1)

---

## 3. Terrain Map Saddle-Point Lookout Spotter

### Scenario

Hiker Arjun searches a 3-by-3 elevation grid for a special lookout point that is the lowest elevation in its row and simultaneously the highest elevation in its column.

### Problem Requirement

Find the saddle point in the given matrix and print its value along with its 1-based row and column positions.

### Approach

1. Find the minimum element in each row.
2. Identify its column index.
3. Verify whether the element is the maximum in its column.
4. If both conditions are satisfied, print the saddle point.
5. If no saddle point exists, display an appropriate message.

### Sample Input

```text
3  7  8
9  11 13
15 16 17
```

### Sample Output

```text
Saddle Point: 15 at (Row 3, Col 1)
```

### Complexity Analysis

For the row-minimum and column-verification approach:

- Time Complexity: O(m × (n + m))
- Auxiliary Space Complexity: O(1)

---

## 4. Number Triangle Pascal Rows Builder

### Scenario

Math teacher Anita draws five symmetrical rows of Pascal's Triangle on the chalkboard. Every inner element is equal to the sum of the two elements directly above it.

### Problem Requirement

Generate and print the first N rows of Pascal's Triangle.

### Approach

1. Initialize the first row with `1`.
2. Start every new row with `1`.
3. Calculate each inner element using the previous row.
4. End every new row with `1`.
5. Repeat until N rows are generated.

### Formula

```text
triangle[r][c] = triangle[r-1][c-1] + triangle[r-1][c]
```

### Sample Input

```text
Rows: 5
```

### Sample Output

```text
1
1 1
1 2 1
1 3 3 1
1 4 6 4 1
```

### Complexity Analysis

When storing all generated rows:

- Time Complexity: O(n²)
- Space Complexity: O(n²)

---

## 5. Daily Profit Best Unbroken Streak Total

### Scenario

Shop owner Harish records daily net profit and loss across eight days. He wants to determine the maximum combined profit earned during any contiguous stretch of days.

### Problem Requirement

Find the maximum sum of any non-empty contiguous subarray.

### Approach – Kadane's Algorithm

1. Initialize the current sum and maximum sum with the first element.
2. Traverse the remaining array elements.
3. Decide whether to extend the current subarray or start a new subarray.
4. Update the maximum sum whenever a higher sum is found.
5. Print the maximum contiguous subarray sum.

### Formula

```text
currentSum = max(arr[i], currentSum + arr[i])
maxSum = max(maxSum, currentSum)
```

### Sample Input

```text
8
-2 1 -3 4 -1 2 1 -5
```

### Sample Output

```text
Best Unbroken Streak Total: 6
```

### Explanation

The maximum-sum contiguous subarray is:

```text
[4, -1, 2, 1]

Sum = 4 - 1 + 2 + 1 = 6
```
