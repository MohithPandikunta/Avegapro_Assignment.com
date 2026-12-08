# Manual Test Cases — OrangeHRM Login & Authentication Module

**Application:** OrangeHRM Demo (`https://opensource-demo.orangehrmlive.com`)  
**Module:** Login & Authentication  
**Coverage Summary:** 7 test cases (2 Positive, 3 Negative, 2 Boundary Value)

> **Automated Subset:** `TC-01`, `TC-03`, and `TC-05` are automated under [`ui-tests/src/test/java/testCases/`](../ui-tests/src/test/java/testCases/) (`TC001_ValidLoginTest.java`, `TC002_InvalidLoginTest.java`, `TC003_UnauthorizedAccessTest.java`).

| TC ID | Category | Test Description | Steps | Expected Result | Priority |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-01** | Positive | Successful login with valid administrator credentials | 1. Navigate to `/web/index.php/auth/login`.<br>2. Enter Username `Admin` and Password `admin123`.<br>3. Click **Login**. | User is authenticated, redirected to `/web/index.php/dashboard/index`, and the **Dashboard** heading is visible. | High |
| **TC-02** | Positive | Logout terminates active user session cleanly | 1. Log in as `Admin` (`admin123`).<br>2. Click the user profile menu in the top-right corner and select **Logout**.<br>3. Click the browser **Back** button or open `/web/index.php/dashboard/index`. | Session is invalidated, user returns to `/web/index.php/auth/login`, and navigating back does not restore access to the Dashboard. | Medium |
| **TC-03** | Negative | Login fails when valid username is paired with an invalid password | 1. Navigate to `/web/index.php/auth/login`.<br>2. Enter Username `Admin` and invalid Password `wrongPassword123`.<br>3. Click **Login**. | Login is rejected, the alert message **`Invalid credentials`** is displayed, and the user remains on `/web/index.php/auth/login`. | High |
| **TC-04** | Negative | Login fails when mandatory Username or Password fields are left blank | 1. Navigate to `/web/index.php/auth/login`.<br>2. Leave both **Username** and **Password** empty.<br>3. Click **Login**. | Form submission is blocked and inline **`Required`** validation messages appear beneath both empty fields. | High |
| **TC-05** | Negative | Unauthenticated user cannot access protected module URL directly (unauthorized access) | 1. Open a fresh browser session without logging in.<br>2. Navigate directly to `https://opensource-demo.orangehrmlive.com/web/index.php/claim/submitClaim`. | Access is denied; the application immediately redirects to `/web/index.php/auth/login` and renders the login form. | High |
| **TC-06** | Boundary | Whitespace-only input in Username or Password is rejected | 1. Navigate to `/web/index.php/auth/login`.<br>2. Enter `"   "` (spaces only) in **Username** and **Password**.<br>3. Click **Login**. | System treats whitespace-only input as empty/invalid (`Required` or `Invalid credentials`) and denies access. | Medium |
| **TC-07** | Boundary | Oversized Username/Password input (256+ characters) is handled safely | 1. Navigate to `/web/index.php/auth/login`.<br>2. Enter a 256-character string in **Username** and **Password**.<br>3. Click **Login**. | Application handles the oversized payload gracefully (no 500 error or UI crash) and rejects authentication with `Invalid credentials`. | Medium |
