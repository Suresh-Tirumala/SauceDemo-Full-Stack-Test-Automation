# SauceDemo — Full-Stack Test Automation Suite

> **Portfolio Capstone Project** demonstrating end-to-end SDET/QA Automation skills:  
> Manual Testing · Selenium WebDriver · TestNG · Page Object Model · API Testing · CI/CD · Performance Testing

---

## 📋 Project Overview

This project is a professional-grade test automation suite targeting [SauceDemo](https://www.saucedemo.com/) — a public demo e-commerce application built for Selenium practice. It mirrors an 8-week QA training curriculum and is designed to showcase real-world SDET skills for job interviews.

**What's covered:**
- 15 structured manual test cases
- Full Page Object Model with 6 page classes
- 15 automated TestNG tests (mapped 1:1 to manual test cases)
- Data-driven login tests from a CSV file
- Auto-screenshot capture on test failure with ExtentReports HTML output
- 10-request Postman API collection against reqres.in
- Jenkins CI pipeline (Jenkinsfile, parameterized)
- JMeter performance test plan (50 VUs, login flow)

---

## 🛠️ Tech Stack

| Layer | Technology | Version |
|---|---|---|
| Language | Java | 17 |
| Build Tool | Maven | 3.9+ |
| UI Automation | Selenium WebDriver | 4.21.0 |
| Driver Management | WebDriverManager | 5.8.0 |
| Test Framework | TestNG | 7.10.2 |
| Reporting | ExtentReports (Spark) | 5.1.1 |
| Data Parsing | OpenCSV | 5.9 |
| API Testing | Postman | (collection v2.1) |
| CI/CD | Jenkins | LTS |
| Performance | Apache JMeter | 5.6.3 |

---

## 📁 Project Structure

```
saucedemo-automation/
│
├── pom.xml                          ← Maven dependencies & plugins
├── testng.xml                       ← TestNG suite definition
├── Jenkinsfile                      ← Declarative pipeline for CI
├── .gitignore
│
├── src/
│   ├── main/java/com/saucedemo/
│   │   ├── pages/                   ← Page Object Model classes
│   │   │   ├── LoginPage.java
│   │   │   ├── ProductsPage.java
│   │   │   ├── CartPage.java
│   │   │   ├── CheckoutStepOnePage.java
│   │   │   ├── CheckoutStepTwoPage.java
│   │   │   └── CheckoutCompletePage.java
│   │   └── utils/
│   │       ├── DriverFactory.java   ← Chrome/Firefox, headless mode
│   │       ├── TestConstants.java   ← All URLs, credentials, error strings
│   │       └── ScreenshotUtils.java ← Timestamped PNG capture
│   │
│   └── test/
│       ├── java/com/saucedemo/
│       │   ├── tests/
│       │   │   ├── BaseTest.java    ← @BeforeMethod/@AfterMethod driver lifecycle
│       │   │   ├── LoginTest.java   ← TC-001 to TC-005 + DataProvider
│       │   │   ├── ProductTest.java ← TC-006 to TC-008 (sorting)
│       │   │   ├── CartTest.java    ← TC-009 to TC-011 (cart ops)
│       │   │   └── CheckoutTest.java← TC-012 to TC-015 (checkout flow)
│       │   └── utils/
│       │       ├── TestListener.java        ← TestNG listener + ExtentReports bridge
│       │       └── ExtentReportManager.java ← HTML report singleton
│       └── resources/
│           └── testdata/
│               └── login_credentials.csv    ← DataProvider test data
│
├── docs/
│   ├── manual_test_cases.md         ← Stage 2: 15 manual test cases
│   ├── jenkins_setup.md             ← Stage 7: Jenkins setup guide
│   ├── api-testing/
│   │   └── ReqRes_API_Collection.postman_collection.json
│   └── performance/
│       ├── SauceDemo_Performance.jmx
│       └── jmeter_guide.md
│
└── test-output/                     ← Generated at runtime (gitignored)
    ├── ExtentReport_<timestamp>.html
    └── screenshots/
```

---

## 🚀 How to Run the Tests Locally

### Prerequisites
- Java 17+ installed (`java -version`)
- Maven 3.9+ installed (`mvn -version`)
- Google Chrome installed (latest)
- Internet connection (WebDriverManager downloads ChromeDriver automatically)

### Run the full test suite
```bash
mvn clean test
```

### Run headless (no browser window)
```bash
mvn clean test -Dheadless=true
```

### Run with Firefox
```bash
mvn clean test -Dbrowser=firefox
```

### Run a specific test class only
```bash
mvn clean test -Dtest=LoginTest
```

### Run only smoke tests (by group)
```bash
mvn clean test -Dgroups=smoke
```

### After the run — view the report
Open `test-output/ExtentReport_<timestamp>.html` in any browser.  
Screenshots of failed tests are embedded directly in the report.

---

## 🔄 How the CI Pipeline Works

The `Jenkinsfile` defines a **declarative pipeline** with these stages:

```
Checkout → Compile → Run TestNG Suite → Publish Reports
```

1. **Checkout** — Jenkins pulls the latest code from GitHub
2. **Build** — `mvn clean compile test-compile` compiles all source files
3. **Test** — `mvn test` runs the TestNG suite via Surefire plugin  
   - Browser type and headless mode are parameterized
4. **Reports** — TestNG XML results are published via the TestNG Jenkins plugin;  
   ExtentReports HTML is archived as a build artifact and served via HTML Publisher

### To trigger locally (without Jenkins):
```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

---

## 🌐 API Testing — Postman Collection

**Target:** https://reqres.in/ (free public fake REST API)

Import `docs/api-testing/ReqRes_API_Collection.postman_collection.json` into Postman.

| # | Method | Endpoint | Asserts |
|---|---|---|---|
| 01 | GET | `/api/users?page=1` | 200, data array, pagination fields |
| 02 | GET | `/api/users/2` | 200, correct user ID, email format |
| 03 | GET | `/api/users/999` | 404, empty body |
| 04 | POST | `/api/users` | 201, name/job echo, id returned |
| 05 | PUT | `/api/users/2` | 200, name/job updated, updatedAt present |
| 06 | PATCH | `/api/users/2` | 200, partial update, updatedAt present |
| 07 | DELETE | `/api/users/2` | 204, empty body |
| 08 | POST | `/api/register` | 200, id and token returned |
| 09 | POST | `/api/register` (bad) | 400, error message |
| 10 | GET | `/api/users?delay=3` | 200, data returned, < 10s |

---

## ⚡ Performance Testing — JMeter

**Test plan:** `docs/performance/SauceDemo_Performance.jmx`

| Parameter | Value |
|---|---|
| Virtual Users | 50 |
| Ramp-Up Time | 60 seconds |
| Loops per User | 3 |
| Flow Tested | Login page → POST credentials → Inventory page |

### Run via CLI:
```bash
jmeter -n \
  -t docs/performance/SauceDemo_Performance.jmx \
  -l test-output/jmeter_results.jtl \
  -e -o test-output/jmeter_html_report/
```
Then open `test-output/jmeter_html_report/index.html`.

See `docs/performance/jmeter_guide.md` for full metric explanations.

---

## 🧠 Key Technical Challenges Solved

This capstone project tackles real-world automation challenges to demonstrate senior-level SDET problem-solving:

- **React Synthetic Events (`CheckoutStepOnePage`)**: SauceDemo is built with React. Native Selenium `sendKeys()` following a `.clear()` failed to trigger React's `onChange` state, leaving form fields logically empty. Solved by injecting JavaScript (`dispatchEvent(new Event('input'))`) to interface directly with React's event listener.
- **TestNG WebDriver Race Conditions (`TestListener`)**: Capturing screenshots on test failures using TestNG `ITestListener` can crash the JVM if the browser window is closed prematurely (especially during DataProvider teardowns). Solved by implementing defensive `NoSuchWindowException` handling and reflection-based driver retrieval in the listener.
- **Singleton Pattern for Reporting (`ExtentReportManager`)**: Ensured thread-safe, centralized HTML report generation using the Singleton design pattern, allowing global access to the ExtentReports instance without passing objects through the test lifecycle.
- **Centralized Test Configuration (`TestConstants`)**: Eradicated "magic strings" entirely. All URLs, credentials, expected error messages, and product names are housed in a single constants file, making maintenance a breeze if the UI copy changes.

---

## 📊 Test Summary

### Selenium / TestNG Results

| Test Class | TCs Covered | Tests | Expected |
|---|---|---|---|
| LoginTest | TC-001 to TC-005 | 6 (incl. DataProvider) | ✅ Pass |
| ProductTest | TC-006 to TC-008 | 3 | ✅ Pass |
| CartTest | TC-009 to TC-011 | 3 | ✅ Pass |
| CheckoutTest | TC-012 to TC-015 | 4 | ✅ Pass |
| **Total** | **15 manual TCs** | **16 automated tests** | |

### Known SauceDemo Observations (Not Bugs — by Design)

| Finding | Description |
|---|---|
| `problem_user` broken images | Product images fail to load for `problem_user` — intentional for UI defect practice |
| `performance_glitch_user` slow loads | 3–5s extra delay on login — intentional for timing test practice |
| No real backend | Cart/checkout submissions don't persist — it's a frontend-only simulation |
| No authentication tokens | Session is cookie-based in-browser only |

---

## 👨‍💻 Author

Built as a portfolio capstone project to demonstrate professional SDET skills:  
manual testing · automation · API testing · CI/CD · performance testing.

Suitable for: QA Automation Engineer, SDET, Test Engineer roles.
