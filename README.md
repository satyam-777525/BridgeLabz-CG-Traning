# BridgeLabz – Java Programming Practice

This repository contains 8 Java programming problems completed as part of BridgeLabz training. These problems focus on logical thinking, conditional statements, mathematical calculations, and real-life problem-solving using Java.

## Day 1 Problems

### 1. Annual Personal Income Tax Calculator
Calculate annual income tax using a progressive tax slab system. Different portions of income are taxed at different rates. Also calculate health cess, total tax, and net income.

**Example:**
- Input: Annual Income = ₹800000
- Tax is calculated according to the applicable tax slabs.
- Output: Tax amount, cess, and net income.

### 2. Freight Cargo Tariff Calculator
Calculate the total freight charges based on cargo weight, delivery zone, hazardous cargo, and priority service. Additional charges are applied depending on the selected services.

**Example:**
- Input: Weight = 100 kg, Zone = A, Hazardous = Yes, Priority = Yes
- Output: Total freight charges after applying all additional costs.

### 3. Calendar Next-Day Calculator
Find the next date after a given date. The program handles different month lengths, including February and leap-year conditions.

**Example:**
- Input: 28/02/2024
- Output: 29/02/2024

### 4. Clock Angle Calculator
Calculate the smaller angle between the hour hand and minute hand of an analog clock for a given time.

**Example:**
- Input: 3:30
- Output: 75 degrees

## Day 2 Problems

### 5. Quadratic Roots Calculator
Calculate the roots of a quadratic equation using its coefficients (a, b, c). The discriminant determines whether the roots are real and distinct, real and equal, or imaginary.

**Example:**
- Input: a = 1, b = -5, c = 6
- Equation: x² - 5x + 6 = 0
- Output: Roots = 2 and 3

### 6. Loan Approval Calculator
Determine whether a customer is eligible for a loan based on given conditions such as salary, credit score, and existing loan obligations. Also determine the applicable interest rate.

**Example:**
- Input: Salary = ₹60000, Credit Score = 750
- Output: Loan approval status and applicable interest rate based on eligibility rules.

### 7. Hotel Room Tariff Calculator
Calculate the total hotel room charges based on room type, season, weekend booking, and breakfast selection. Additional charges are applied according to the given conditions.

**Example:**
- Input: Room Type = Deluxe, Season = Peak, Weekend = Yes, Breakfast = Yes
- Output: Total hotel booking charges.

### 8. Rectangle Overlap Calculator
Check whether two rectangles overlap using their coordinates. If they overlap, calculate the area of their intersection.

**Example:**
- Rectangle 1: (0, 0) to (4, 4)
- Rectangle 2: (2, 2) to (6, 6)
- Output: Rectangles overlap, Overlapping Area = 4 square units.

# BLDay3

## 9. Smart Thermostat Seasonal Energy Mode Selector

**Description:**

A thermostat system selects the appropriate cooling or heating mode based on the season and current room temperature.

**Conditions:**
- Summer (S):
  - Above 28°C → High Cool
  - 23°C to 28°C → Eco Cool
  - Below 23°C → Fan Only
- Winter (W):
  - Below 16°C → High Heat
  - 16°C to 22°C → Eco Heat
  - Above 22°C → Fan Only

**Concepts Used:**
- If-else-if statements
- Nested conditions
- Character input handling

**Example Input:**
```text
Season: S
Room Temperature: 26
```

**Example Output:**
```text
Season: Summer | Temp: 26 C -> Mode: Eco Cool
```

---

## 10. Combined Access Rights Checker (View, Edit, Delete)

**Description:**

A permission management system uses numeric flags to represent different access rights. The program checks whether View, Edit, and Delete permissions are available using a single permission code.

**Permission Flags:**

| Permission | Flag Value |
|---|---:|
| View | 1 |
| Edit | 2 |
| Delete | 4 |

**Concepts Used:**
- Bitwise AND (`&`) operator
- Conditional operator (Ternary)
- Independent permission checking

**Example Input:**
```text
Permission Code: 5
```

**Example Output:**
```text
Code 5 -> View: Yes | Edit: No | Delete: Yes
```

**Explanation:**

Permission code 5 contains View (1) and Delete (4) permissions. Edit (2) is not available.

---

## 11. University Ending Score & Honors Standing Converter

**Description:**

A university grading system calculates the percentage and 10-point score from three subject marks and determines the student's final academic standing.

**Grading Conditions:**
- Score >= 8.5 and every subject >= 50 → First Division with Distinction
- Score >= 6.0 → First Division
- Score >= 4.0 → Pass
- Score below 4.0 or any subject below 40 → Fail

**Concepts Used:**
- Arithmetic calculations
- If-else-if statements
- Logical AND (`&&`) and OR (`||`) operators
- Multiple condition checking

**Example Input:**
```text
Marks: 92, 88, 90
```

**Example Output:**
```text
Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
```

**Explanation:**

The total marks are 270 out of 300, resulting in 90% and a 9.00/10 score. Since all subjects are above 50 and the score is above 8.5, the student receives First Division with Distinction.

---

## 12. Water Supply Meter Tiered Commercial Bill

**Description:**

A commercial water billing system calculates the total bill based on water consumption using three progressive pricing slabs. It also applies a conservation rebate or a high-usage levy depending on consumption.

**Pricing Slabs:**

| Water Consumption | Rate per kL |
|---|---:|
| First 20 kL | Rs 15 |
| Next 30 kL | Rs 28 |
| Above 50 kL | Rs 42 |

**Additional Conditions:**
- Usage below 15 kL → Rs 100 conservation rebate
- Usage above 60 kL → 12% water-stress levy on usage charge

**Concepts Used:**
- Progressive slab calculations
- If-else-if statements
- Percentage calculations
- Arithmetic operations

**Example Input:**
```text
Usage: 65 kL
```

**Example Calculation:**
```text
First 20 kL  = 20 × 15 = Rs 300
Next 30 kL   = 30 × 28 = Rs 840
Remaining 15 = 15 × 42 = Rs 630

Usage Charge = Rs 1770
Levy         = 1770 × 12% = Rs 212.40
Total Bill   = Rs 1982.40
```

**Example Output:**
```text
Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40
```

---
# Day 4 Problems

### 13. Train Arrival Time Calculator
- Calculates train arrival time by adding travel duration to departure time.
- Converts departure time into total minutes.
- Calculates day rollover using division and modulo.
- Displays arrival time in HH:MM format with days ahead.

### 14. Parcel Delivery Priority Lane Score Assigner
- Calculates parcel priority score based on shipment conditions.
- Adds points for fragile, perishable, express and long-distance parcels.
- Assigns priority tiers based on the final score:
  - Tier-1 Urgent (Score >= 80)
  - Tier-2 Fast (Score 40–79)
  - Tier-3 Standard (Score < 40)
    
### 15. Coin Change Calculator
- Calculates the change amount after deducting ticket fare from the paid amount.
- Uses a greedy approach to distribute change using Indian currency denominations.
- Denominations used: Rs. 500, 200, 100, 50, 10, 2 and 1.
- Counts and displays the number of notes and coins required for each denomination.



## Day 5 Problems

### 16. Spiral Matrix Traversal
- **Description:** Print all elements of a matrix in clockwise spiral order using four boundaries: top, bottom, left, and right.
- **Example:**
  ```text
  Input:
  [[1, 2, 3],
   [4, 5, 6],
   [7, 8, 9]]

  Output:
  1 2 3 6 9 8 7 4 5
  ```

### 17. Rotate Matrix 90 Degrees Clockwise
- **Description:** Rotate a square matrix 90 degrees clockwise in place using transpose and reverse each row.
- **Example:**
  ```text
  Input:
  [[1, 2, 3],
   [4, 5, 6],
   [7, 8, 9]]

  Output:
  [[7, 4, 1],
   [8, 5, 2],
   [9, 6, 3]]
  ```

### 18. Saddle Point in Matrix
- **Description:** Find an element that is the minimum in its row and maximum in its column.
- **Example:**
  ```text
  Input:
  [[3, 7, 8],
   [9, 11, 13],
   [15, 16, 17]]

  Output:
  Saddle Point: 15
  Position: Row 3, Col 1
  ```

### 19. Pascal's Triangle (5 Rows)
- **Description:** Generate the first 5 rows of Pascal's Triangle. Every row starts and ends with 1, and inner elements are calculated by adding the two elements directly above them.
- **Example:**
  ```text
  Input:
  Rows = 5

  Output:
  1
  1 1
  1 2 1
  1 3 3 1
  1 4 6 4 1
  ```

**Language:** Java
## Language
**Java**

## Concepts Covered
- Variables and Data Types
- Conditional Statements (if-else)
- Arithmetic and Logical Operators
- Mathematical Calculations
- Scanner Class for User Input
- Problem-Solving and Logical Thinking
