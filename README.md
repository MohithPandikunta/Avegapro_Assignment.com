# QA Engineer Take-Home Assignment — Test Design & Automation

## Application Under Test
* **UI Application:** [OrangeHRM Open Source Demo](https://opensource-demo.orangehrmlive.com) (`https://opensource-demo.orangehrmlive.com`)
  * **Module Tested:** **Claim (Expense Claim Submission)**
  * **Why chosen:** Publicly hosted (zero local Docker setup for reviewers) and includes a realistic finance/expense workflow (`Submit Claim` + `Add Expense` with Event, Currency, Date, and Amount validation).
* **API Application:** [JSONPlaceholder](https://jsonplaceholder.typicode.com) (`https://jsonplaceholder.typicode.com`)
  * **Why chosen:** OrangeHRM's REST API requires session authentication via UI login, so JSONPlaceholder provides a clean, keyless public REST API for reliable `GET`, `POST`, `404`, and JSON Schema validation tests.

---

## Frameworks & Languages
* **Language:** Java (compiled with target release 17; verified on JDK 25)
* **Build Tool:** Apache Maven
* **UI Automation (`ui-tests/`):** Selenium WebDriver (`4.27.0`) + TestNG (`7.10.2`) using the **Page Object Model (POM)** and explicit `WebDriverWait` conditions (no `Thread.sleep()`).
* **API Automation (`api-tests/`):** RestAssured (`5.5.0`) + `json-schema-validator` + TestNG (`7.10.2`), with base URLs externalized in `config.properties`.

---

## Repository Structure
```text
├── README.md
├── test-cases/
│   └── manual-test-cases.md
├── ui-tests/
│   ├── pom.xml
│   ├── testng.xml
│   └── src/test/
│       ├── java/
│       │   ├── pageObject/
│       │   │   ├── BasePage.java
│       │   │   ├── ClaimConfigPage.java
│       │   │   ├── ClaimPage.java
│       │   │   └── LoginPage.java
│       │   ├── testBase/
│       │   │   └── BaseClass.java
│       │   ├── testCases/
│       │   │   ├── TC001_SubmitExpenseClaimTest.java
│       │   │   ├── TC002_ClaimValidationTest.java
│       │   │   └── TC003_UnauthorizedClaimAccessTest.java
│       │   └── utilities/
│       │       ├── ConfigReader.java
│       │       └── ExtentReportManager.java
│       └── resources/config.properties
└── api-tests/
    ├── pom.xml
    ├── testng.xml
    └── src/test/
        ├── java/
        │   ├── config/ApiConfig.java
        │   ├── listeners/ExtentReportListener.java
        │   └── tests/ApiTests.java
        └── resources/
            ├── config.properties
            └── schemas/post-schema.json
```

---

## Setup & How to Run Tests

### Prerequisites
* Java 17 or higher
* Apache Maven 3.9+
* Google Chrome (Selenium Manager automatically resolves the matching ChromeDriver)

### 1. Run UI Automation (`ui-tests/`)
```bash
cd ui-tests
mvn test
```
* Runs headless by default (`headless=true` in `ui-tests/src/test/resources/config.properties`).
* To watch the browser interactively:
  ```bash
  mvn test -Dheadless=false
  ```

### 2. Run API Automation (`api-tests/`)
```bash
cd api-tests
mvn test
```
* Base URL is read from `api-tests/src/test/resources/config.properties` (overridable via `-DbaseUrl=...`).

### 3. View Test Reports
Both modules generate dark-theme ExtentReports Spark HTML reports after execution:
* UI report: `ui-tests/target/extent-reports/ExtentReport.html`
* API report: `api-tests/target/extent-reports/ExtentReport.html`

---

## Assumptions & Limitations
* **Shared Public Demo Environment:** The OrangeHRM demo (`opensource-demo.orangehrmlive.com`) resets periodically and is shared by public testers. If active Claim Events or Expense Types are cleared after a reset, `ClaimConfigPage` automatically creates an active Event/Expense Type before submitting the claim in `TC-01`.
* **Mock API Persistence:** JSONPlaceholder simulates `POST /posts` (`201 Created`) without persisting new records on the server, so assertions validate the returned payload, generated `id`, and JSON schema rather than subsequent `GET` persistence.
* **Manual vs. Automated Scope:** All 7 scenarios are documented in [`test-cases/manual-test-cases.md`](test-cases/manual-test-cases.md). In line with the assignment scope (2–3 automated UI tests), `TC-01` (positive claim + expense submission), `TC-03` (missing mandatory fields validation), and `TC-05` (unauthorized direct URL redirect) are automated, while `TC-02`, `TC-04`, `TC-06`, and `TC-07` remain manual test cases.
