
# Bug Report 

---

**Bug ID:** BUG-01

**Bug Title:** Infinite loading spinner with "Invalid Parameter" error when adding an expense with Amount 0.

**Module:** Claim > Submit Claim > Add Expense

**Severity:** Major

**Priority:** High

**Environment:** https://opensource-demo.orangehrmlive.com

**Related Test Case:** TC012

**Precondition:** User must be logged in with valid administrator credentials.

**Steps to Reproduce:** Login with valid credentials > Navigate to Claim > Click Submit Claim > Select valid Event and Currency > Click Create > Click Add under Expenses > Select Expense Type and Date > Enter Amount 0 > Click Save.

**Actual Result:** The system displays an error message "Invalid Parameter". However, the loading spinner continues spinning indefinitely, and the Add Expense modal becomes unresponsive until the page is refreshed.

**Expected Result:** The system should display a clear validation message, such as "Amount must be greater than 0", stop the loading spinner, and allow the user to correct the amount without refreshing the page.

**Impact:** User is unable to continue adding expenses or interact with the modal without refreshing the page.


---
