# Manual Test Cases — OrangeHRM (`https://opensource-demo.orangehrmlive.com`)

---

## Module 1: Login & Authentication (7 Test Cases)

**Coverage Summary:** 2 Positive, 3 Negative, 2 Boundary Value  
**Automated Subset:** `TC-01`, `TC-03`, and `TC-04` are automated under [`ui-tests/src/test/java/testCases/`](../ui-tests/src/test/java/testCases/) (`TC001_ValidLoginTest.java`, `TC002_InvalidLoginTest.java`, `TC003_EmptyLoginFieldsTest.java`).

| TC ID | Category | Test Description | Steps | Expected Result | Severity | Priority |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-01** | Positive | Successful login with valid administrator credentials | 1. Navigate to `/web/index.php/auth/login`.<br>2. Enter Username `Admin` and Password `admin123`.<br>3. Click **Login**. | User is authenticated, redirected to `/web/index.php/dashboard/index`, and the **Dashboard** heading is visible. | Critical | High |
| **TC-02** | Positive | Logout terminates active user session cleanly | 1. Log in as `Admin` (`admin123`).<br>2. Click the user profile menu in the top-right corner and select **Logout**.<br>3. Click the browser **Back** button or open `/web/index.php/dashboard/index`. | Session is invalidated, user returns to `/web/index.php/auth/login`, and navigating back does not restore access to the Dashboard. | Major | Medium |
| **TC-03** | Negative | Login fails when valid username is paired with an invalid password | 1. Navigate to `/web/index.php/auth/login`.<br>2. Enter Username `Admin` and invalid Password `wrongPassword123`.<br>3. Click **Login**. | Login is rejected, the alert message **`Invalid credentials`** is displayed, and the user remains on `/web/index.php/auth/login`. | Critical | High |
| **TC-04** | Negative | Login fails when mandatory Username or Password fields are left blank | 1. Navigate to `/web/index.php/auth/login`.<br>2. Leave both **Username** and **Password** empty.<br>3. Click **Login**. | Form submission is blocked and inline **`Required`** validation messages appear beneath both empty fields. | Major | High |
| **TC-05** | Negative | Login fails when an unregistered username is entered | 1. Navigate to `/web/index.php/auth/login`.<br>2. Enter unregistered Username `UnknownUser` and Password `admin123`.<br>3. Click **Login**. | Authentication is rejected, the alert message **`Invalid credentials`** is displayed, and the user remains on `/web/index.php/auth/login`. | Critical | High |
| **TC-06** | Boundary | Whitespace-only input in Username or Password is rejected | 1. Navigate to `/web/index.php/auth/login`.<br>2. Enter `"   "` (spaces only) in **Username** and **Password**.<br>3. Click **Login**. | System treats whitespace-only input as empty/invalid (`Required` or `Invalid credentials`) and denies access. | Minor | Medium |
| **TC-07** | Boundary | Oversized Username/Password input (256+ characters) is handled safely | 1. Navigate to `/web/index.php/auth/login`.<br>2. Enter a 256-character string in **Username** and **Password**.<br>3. Click **Login**. | Application handles the oversized payload gracefully (no 500 error or UI crash) and rejects authentication with `Invalid credentials`. | Major | Medium |

---

## Module 2: Claim — Expense Submission & Amount Validation (6 Test Cases)

**Coverage Summary:** 2 Positive, 2 Negative, 2 Boundary Value (Finance Amount Rules)  
**Automated Subset:** `TC-08` and `TC-10` are automated under [`ui-tests/src/test/java/testCases/`](../ui-tests/src/test/java/testCases/) (`TC004_SubmitClaimTest.java`, `TC005_ClaimValidationTest.java`).

| TC ID | Category | Test Description | Steps | Expected Result | Severity | Priority |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-08** | Positive | Submit a valid expense claim with a positive amount (`125.50`) | 1. Log in as `Admin` (`admin123`) and go to **Claim → Submit Claim**.<br>2. Select a valid **Event** and **Currency**, then click **Create**.<br>3. Under **Expenses**, click **Add**, select **Expense Type**, enter today's **Date**, enter **Amount** `125.50`, and click **Save**.<br>4. Click **Submit**. | Claim is created with a unique ID, the `125.50` expense row appears in the table, and submitting shows a confirmation toast. | Critical | High |
| **TC-09** | Positive | Save an expense claim draft (`Initiated`) with multiple line items | 1. Create a Claim as in `TC-08`.<br>2. Add two valid expenses (`50.00` and `75.25`) without clicking **Submit**.<br>3. Open **Claim → My Claims**. | Both expenses are saved, the claim status is `Initiated`, and the total claimed amount equals `125.25`. | Major | Medium |
| **TC-10** | Negative | Creating a claim without mandatory `Event` and `Currency` fails | 1. Navigate to **Claim → Submit Claim**.<br>2. Leave **Event** and **Currency** unselected (`-- Select --`).<br>3. Click **Create**. | Form submission is blocked, inline **`Required`** validation messages appear under both dropdowns, and URL stays on `/claim/submitClaim`. | Major | High |
| **TC-11** | Negative | Adding an expense with non-numeric invalid amount (`abc`) fails | 1. Open a draft claim and click **Add** under **Expenses**.<br>2. Select **Expense Type** and **Date**, enter `abc` in **Amount**, and click **Save**. | Modal remains open, a numeric validation error is displayed under **Amount**, and no invalid row is saved. | Major | High |
| **TC-12** | Boundary | Adding an expense with amount = `0` or negative value (`-10.00`) is rejected | 1. Open a draft claim and click **Add** under **Expenses**.<br>2. Select **Expense Type** and **Date**, enter `0` in **Amount**, and click **Save**.<br>3. Repeat with `-10.00`. | Zero and negative amounts are rejected with a validation error (must be greater than `0`), and no expense row is added. | Critical | High |
| **TC-13** | Boundary | Adding an expense with >2 decimal places (`10.123`) or above max limit (`10000000000.00`) | 1. Open a draft claim and click **Add** under **Expenses**.<br>2. Select **Expense Type** and **Date**, enter `10.123`, and click **Save**.<br>3. Repeat with `10000000000.00`. | System enforces 2-decimal currency precision and maximum numeric bounds with a validation message. | Minor | Medium |
