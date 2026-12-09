# QA Engineer Take-Home Assignment — Test Design & Automation

## Application Under Test
* **UI Application:** [OrangeHRM Open Source Demo](https://opensource-demo.orangehrmlive.com) (`https://opensource-demo.orangehrmlive.com`)
  * **Modules Tested:** **Login & Authentication** and **Claim (Submit Claim & Expense Amount)**
  * **Why chosen:** Publicly hosted (zero local Docker setup for reviewers) and allows clean, deterministic UI tests without flakiness from shared demo data resets.
* **API Application:** [JSONPlaceholder](https://jsonplaceholder.typicode.com) (`https://jsonplaceholder.typicode.com`)
  * **Why chosen:** OrangeHRM's REST API requires browser session authentication, so JSONPlaceholder provides a clean, keyless public REST API for reliable `GET`, `POST`, `404`, and JSON Schema validation tests.

---

## Frameworks & Languages
* **Language:** Java (compiled with target release 17; verified on JDK 25)
* **Build Tool:** Apache Maven
* **UI Automation (`ui-tests/`):** Selenium WebDriver (`4.54.0`) + TestNG (`7.10.2`) using the **Page Object Model (POM)** and explicit `WebDriverWait` conditions (no `Thread.sleep()`).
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
│   ├── grouping.xml
│   ├── crossbrowsertesting.xml
│   └── src/test/
│       ├── java/
│       │   ├── pageObject/
│       │   │   ├── BasePage.java
│       │   │   ├── ClaimPage.java
│       │   │   ├── DashboardPage.java
│       │   │   └── LoginPage.java
│       │   ├── testBase/
│       │   │   └── BaseClass.java
│       │   ├── testCases/
│       │   │   ├── TC001_ValidLoginTest.java
│       │   │   ├── TC002_InvalidLoginTest.java
│       │   │   ├── TC003_EmptyLoginFieldsTest.java
│       │   │   ├── TC004_SubmitClaimTest.java
│       │   │   └── TC005_ClaimValidationTest.java
│       │   └── utilities/
│       │       ├── ConfigReader.java
│       │       └── ExtentReportManager.java
│       └── resources/config.properties
└── api-tests/
    ├── pom.xml
    ├── testng.xml
    └── src/test/
        ├── java/
        │   ├── testBase/
        │   │   └── BaseApiClass.java
        │   ├── testCases/
        │   │   ├── TC001_GetPostTest.java
        │   │   ├── TC002_CreatePostTest.java
        │   │   └── TC003_NotFoundPostTest.java
        │   └── utilities/
        │       ├── ConfigReader.java
        │       └── ExtentReportManager.java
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
mvn test                                   # Default suite (testng.xml on Chrome)
mvn test -DsuiteXmlFile=grouping.xml       # Group-filtered run (Smoke / Regression / Master)
mvn test -DsuiteXmlFile=crossbrowsertesting.xml  # Cross-browser run (Chrome + Microsoft Edge)
```
* `BaseClass` supports `chrome`, `edge`, `firefox`, and `safari` via `<parameter name="browser">` or `-Dbrowser=...`.
* Runs with a visible browser window by default (`headless=false` in `ui-tests/src/test/resources/config.properties`); pass `-Dheadless=true` for headless mode.

### 2. Run API Automation (`api-tests/`)
```bash
cd api-tests
mvn test
```
* Base URL is read from `api-tests/src/test/resources/config.properties` (overridable via `-DbaseUrl=...`).

### 3. View Test Reports
* **TestNG Emailable Report:** `ui-tests/target/surefire-reports/emailable-report.html` and `api-tests/target/surefire-reports/emailable-report.html`
* **ExtentReports Spark Report:** `ui-tests/target/extent-reports/ExtentReport.html` and `api-tests/target/extent-reports/ExtentReport.html`

---

## Assumptions & Limitations
* **Shared Public Demo Environment:** `opensource-demo.orangehrmlive.com` is a shared public sandbox; UI automation targets the Login & Authentication module so tests remain fast and independent of mutable demo records.
* **Mock API Persistence:** JSONPlaceholder simulates `POST /posts` (`201 Created`) without persisting new records on the server, so assertions validate the returned payload, generated `id`, and JSON schema rather than subsequent `GET` persistence.
* **Manual vs. Automated Scope:** All 13 scenarios across Login (`TC-01`–`TC-07`) and Claim (`TC-08`–`TC-13`) are documented in [`test-cases/manual-test-cases.md`](test-cases/manual-test-cases.md). Automated UI tests cover `TC-01` (valid login), `TC-03` (invalid credentials), `TC-04` (blank required fields), `TC-08` (valid expense claim submission), and `TC-10` (missing Claim Event/Currency validation).
