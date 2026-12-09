
## Manual Test Cases — OrangeHRM

**Application URL:** https://opensource-demo.orangehrmlive.com


Module 1: Login & Authentication

**Total Test Cases:** 7

**Coverage Summary:** 2 Positive, 3 Negative, 2 Boundary Value

**Automated Test Cases:** TC001, TC003, TC004



**TC ID:** TC001

**Priority:** High

**Severity:** Critical

**Category:** Positive

**Test Description:** Verify login with valid credentials.

**Test Steps:** Open login page > Enter Admin and admin123 > Click Login button.

**Expected Result:** Login successful and Dashboard heading is displayed.



**TC ID:** TC002

**Priority:** Medium

**Severity:** Major

**Category:** Positive

**Test Description:** Verify logout functionality.

**Test Steps:** Login with valid credentials > Click user profile menu > Click Logout.

**Expected Result:** User is redirected to the login page, session is terminated, and Dashboard access is denied.



**TC ID:** TC003

**Priority:** High

**Severity:** Critical

**Category:** Negative

**Test Description:** Verify login with an invalid password.

**Test Steps:** Open login page > Enter Admin and wrongPassword123 > Click Login button.

**Expected Result:** Invalid credentials error message is displayed, and the user remains on the login page.

---

**TC ID:** TC004

**Priority:** High

**Severity:** Major

**Category:** Negative

**Test Description:** Verify login with empty Username and Password fields.

**Test Steps:** Open login page > Leave Username and Password fields empty > Click Login button.

**Expected Result:** Required validation messages are displayed below both fields.

---

**TC ID:** TC005

**Priority:** High

**Severity:** Critical

**Category:** Negative

**Test Description:** Verify login with an unregistered username.

**Test Steps:** Open login page > Enter UnknownUser and admin123 > Click Login button.

**Expected Result:** Invalid credentials error message is displayed, and login is rejected.

---

**TC ID:** TC006

**Priority:** Medium

**Severity:** Minor

**Category:** Boundary

**Test Description:** Verify login with whitespace-only input.

**Test Steps:** Open login page > Enter only spaces in Username and Password fields > Click Login button.

**Expected Result:** Required or Invalid credentials validation message is displayed, and login is rejected.

---

**TC ID:** TC007

**Priority:** Medium

**Severity:** Major

**Category:** Boundary

**Test Description:** Verify login with oversized Username and Password input.

**Test Steps:** Open login page > Enter 256 characters in Username and Password fields > Click Login button.

**Expected Result:** Authentication is rejected without any server error or application crash.

---

## Module 2: Claim — Expense Submission & Amount Validation

**Total Test Cases:** 6

**Coverage Summary:** 2 Positive, 2 Negative, 2 Boundary Value

**Automated Test Cases:** TC008, TC010

---

**TC ID:** TC008

**Priority:** High

**Severity:** Critical

**Category:** Positive

**Test Description:** Verify expense claim submission with a valid amount.

**Test Steps:** Login with valid credentials > Navigate to Claim > Click Submit Claim > Select Event and Currency > Click Create > Click Add under Expenses > Select Expense Type and today's Date > Enter Amount 125.50 > Click Save > Click Submit.

**Expected Result:** Claim is created with a unique ID, the expense amount is displayed, and the submission confirmation message appears.

---

**TC ID:** TC009

**Priority:** Medium

**Severity:** Major

**Category:** Positive

**Test Description:** Verify saving a claim draft with multiple expenses.

**Test Steps:** Login with valid credentials > Navigate to Claim > Click Submit Claim > Select Event and Currency > Click Create > Add two valid expenses with amounts 50.00 and 75.25 > Save both expenses without submitting the claim > Navigate to My Claims.

**Expected Result:** Both expenses are saved, claim status is Initiated, and the total amount is 125.25.

---

**TC ID:** TC010

**Priority:** High

**Severity:** Major

**Category:** Negative

**Test Description:** Verify claim creation without selecting mandatory fields.

**Test Steps:** Login with valid credentials > Navigate to Claim > Click Submit Claim > Leave Event and Currency unselected > Click Create.

**Expected Result:** Required validation messages are displayed below both dropdowns, and claim creation is blocked.

---

**TC ID:** TC011

**Priority:** High

**Severity:** Major

**Category:** Negative

**Test Description:** Verify expense creation with a non-numeric amount.

**Test Steps:** Login with valid credentials > Open a draft claim > Click Add under Expenses > Select Expense Type and Date > Enter Amount abc > Click Save.

**Expected Result:** Numeric validation error is displayed, the expense window remains open, and the invalid expense is not saved.

---

**TC ID:** TC012

**Priority:** High

**Severity:** Critical

**Category:** Boundary

**Test Description:** Verify expense creation with zero and negative amounts.

**Test Steps:** Login with valid credentials > Open a draft claim > Click Add under Expenses > Select Expense Type and Date > Enter Amount 0 > Click Save > Repeat the same steps with Amount -10.00.

**Expected Result:** Zero and negative amounts are rejected with appropriate validation messages, and no expense is saved.

---

**TC ID:** TC013

**Priority:** Medium

**Severity:** Minor

**Category:** Boundary

**Test Description:** Verify expense amount decimal precision and maximum amount limit.

**Test Steps:** Login with valid credentials > Open a draft claim > Click Add under Expenses > Select Expense Type and Date > Enter Amount 10.123 > Click Save > Repeat the same steps with Amount 10000000000.00.

**Expected Result:** Amounts exceeding the allowed decimal precision and maximum amount limit are rejected with appropriate validation messages.

---

## Test Coverage Summary

- **Total Modules:** 2
- **Total Test Cases:** 13
- **Positive Test Cases:** 4
- **Negative Test Cases:** 5
- **Boundary Value Test Cases:** 4
- **Automated Test Cases:** 5
- **Remaining Manual Test Cases:** 8
- **Automation Coverage:** 38.46%

## Severity Summary

- **Critical:** 5
- **Major:** 6
- **Minor:** 2

## Priority Summary

- **High:** 8
- **Medium:** 5

## Automation Files

**Automation Path:** ui-tests/src/test/java/testCases/

- TC001_ValidLoginTest.java
- TC002_InvalidLoginTest.java
- TC003_EmptyLoginFieldsTest.java
- TC004_SubmitClaimTest.java
- TC005_ClaimValidationTest.java

---
