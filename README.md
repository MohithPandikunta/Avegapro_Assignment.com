# QA Engineer Take-Home Assignment

This project covers manual testing, UI automation and API automation as part of the QA Engineer take-home assignment.

## 1. Application Under Test

**UI Application:** OrangeHRM

**URL:** https://opensource-demo.orangehrmlive.com

**Modules Tested:**
- Login and Authentication
- Claim Submission
- Expense Amount Validation

I chose OrangeHRM because it is publicly available and provides claim and expense-related workflows suitable for testing.

**API Application:** JSONPlaceholder

**URL:** https://jsonplaceholder.typicode.com

I chose JSONPlaceholder for API testing because the OrangeHRM API requires session authentication.

## 2. Tools and Technologies

- Java
- Selenium WebDriver
- TestNG
- REST Assured
- Maven
- Page Object Model (POM)
- Extent Reports
- Git and GitHub
- Eclipse IDE

## 3. Manual Testing

I have written 13 manual test cases covering the Login and Claim modules.

The test cases include:

- Positive scenarios
- Negative scenarios
- Required field validation
- Boundary value validation

During testing, I also identified an issue where the loading spinner continues indefinitely when submitting an expense with an amount of zero.

- [Manual Test Cases](test-cases/manual-test-cases.md)
- [Bug Report](test-cases/bugs.md)

## 4. UI Automation

UI automation is implemented using Selenium WebDriver, Java and TestNG.

I followed the Page Object Model to separate page elements, methods and test cases. Explicit waits are used instead of Thread.sleep().

**Automated Scenarios:**

| Test Case ID | Scenario |
|---|---|
| TC-01 | Login with valid credentials |
| TC-03 | Login with invalid credentials |
| TC-04 | Login with empty required fields |
| TC-08 | Submit a valid expense claim |
| TC-10 | Claim required field validation |

The framework also supports cross-browser testing, TestNG groups and Extent Reports.

## 5. API Automation

API automation is implemented using REST Assured, Java and TestNG.

| Method | Endpoint | Expected Status |
|---|---|---|
| GET | /posts/1 | 200 OK |
| POST | /posts | 201 Created |
| GET | Invalid post ID | 404 Not Found |

The API tests validate status codes, response fields and JSON schema. The base URL is maintained in the config.properties file.

## 6. Repository Structure

- **test-cases/** – Manual test cases and bug report
- **ui-tests/** – Selenium UI automation framework
  - pageObject – Page elements and methods
  - testBase – Browser setup and teardown
  - testCases – Automated test cases
  - utilities – Configuration and reporting
- **api-tests/** – REST Assured API automation framework
  - testBase – API setup
  - testCases – API test scenarios
  - utilities – Configuration and reporting
- **README.md** – Project documentation
- **.gitignore** – Files excluded from Git

## 7. How to Run the Tests

### Prerequisites

- Java 17 or above
- Apache Maven
- Google Chrome
- Internet connection

### Clone the Repository

```bash
git clone https://github.com/MohithPandikunta/Avegapro_Assignment.com.git
cd Avegapro_Assignment.com
```

### Run UI Tests

```bash
cd ui-tests
mvn test
```

### Run Group-Based Tests

```bash
mvn test -DsuiteXmlFile=grouping.xml
```

### Run Cross-Browser Tests

```bash
mvn test -DsuiteXmlFile=crossbrowsertesting.xml
```

### Run API Tests

From the main project folder:

```bash
cd api-tests
mvn test
```

### Test Reports

After execution, reports can be found in the following locations inside each automation project:

- TestNG Report: `target/surefire-reports/emailable-report.html`
- Extent Report: `target/extent-reports/ExtentReport.html`

## 8. Assumptions and Limitations

- OrangeHRM is a shared public demo application, so test data may change when other users access it.
- JSONPlaceholder is a mock API. POST requests return a successful response but do not permanently save the data.
- I have automated selected positive and negative scenarios. The remaining scenarios are covered in the manual test cases.

## Author

**Mohith Pandikunta**

QA Engineer | Manual Testing | UI Automation | API Testing
