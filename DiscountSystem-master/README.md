 # Account Manager Project

## Group Information
* **Student 1:** [ِRahaf Mohammad Shehadeh Abu Eiada] - [2146805]
* **Student 2:** [Arwa Murad Fuad Sabah] - [2241405]
* **Student 3:** [Amer Ahmad Abdallah Alzyod] - [2238467]
* **Student 4:** [Saja Khaled Farhan Harfoush] - [2136774]

---
## Part A: Input Domain Modeling (IDM)

Below is the partitioning of the input domain based on the system requirements:

| Characteristic ID | Characteristic | Type | Blocks / Choices |
| :--- | :--- | :--- | :--- |
| **q1** | **Customer Type** | String | **C1:** "NEW"<br>**C2:** "REGULAR"<br>**C3:** "PREMIUM" |
| **q2** | **Total Orders (Last Year)** | Integer | **C1:** < 10 (0 to 9)<br>**C2:** >= 10 (10 or more) |
| **q3** | **Newsletter Subscription** | Boolean | **C1:** True (Yes)<br>**C2:** False (No) |

---

## Part B: Pair-Wise Coverage (PWC) Analysis

We applied the Pair-Wise Coverage criterion to derive the following test requirements ($C_1 \times C_2$, $C_1 \times C_3$, $C_2 \times C_3$):

### 1. Customer Type (q1) × Total Orders (q2)
* (NEW, < 10)
* **(NEW, >= 10)** -> *Identified as Infeasible (See justification below)*
* (REGULAR, < 10)
* (REGULAR, >= 10)
* (PREMIUM, < 10)
* (PREMIUM, >= 10)

### 2. Customer Type (q1) × Is Subscribed (q3)
* (NEW, True)
* (NEW, False)
* (REGULAR, True)
* (REGULAR, False)
* (PREMIUM, True)
* (PREMIUM, False)

### 3. Total Orders (q2) × Is Subscribed (q3)
* (< 10, True)
* (< 10, False)
* (>= 10, True)
* (>= 10, False)

---

## Part C: Infeasibility Justification

**Infeasible Pair:** `(Customer Type = "NEW", Total Orders >= 10)`

**Formal Justification:**
According to **Requirement #5** of the system specification ("Exclusion Constraint"), a customer cannot simultaneously hold the status of "NEW" and have a purchase history of 10 or more orders within the last year. This combination represents a logical contradiction in the domain logic, as a "NEW" customer implies no significant prior history that would accumulate to 10+ orders. Therefore, this test requirement is **infeasible**. The system is implemented to throw an `IllegalArgumentException` when this specific combination is encountered.

---

## Part D: Implementation & Testing
* **Source Code:** Located in `src/main/java/DiscountCalculator.java`
* **Unit Tests:** Located in `src/test/java/DiscountCalculatorTest.java`
* **Coverage:** The test suite covers all feasible PWC pairs and explicitly verifies the exception for the infeasible case using `assertThrows`.
* ---

## Part E: AI Usage Declaration

**Q1: Did you use Generative AI tools for this project?**
* Yes.

**Q2: Which tool(s) did you use?**
* Google Gemini.

**Q3: For which parts of the project did you use AI?**
I used AI to assist with the following tasks:
1. **Understanding Requirements:** Clarifying the logic for the "Exclusion Constraint" (Rule #5).
2. **Input Domain Modeling (IDM):** Identifying disjoint and complete blocks for the characteristics.
3. **Test Design:** Deriving the Pair-Wise Coverage (PWC) pairs and identifying the infeasible pair.
4. **Code Generation:** Generating the initial structure of the `DiscountCalculator` class and the JUnit test cases.

**Q4: How did you verify the AI-generated outputs?**
* I manually verified that all **critical points** and edge cases were correctly covered.
* Specifically, I double-checked the logic for the **Infeasible Pair** (New Customer + 10 Orders) to ensure it throws the exception.
* I also verified that the **15% discount cap** is strictly enforced in all scenarios.
* Finally, I ran the JUnit tests to confirm that **all feasible PWC pairs** are fully covered and pass successfully.