# Selenium Java BDD Cucumber Automation Framework

[![Selenium CI](https://github.com/khusbhu/selenium-java-bdd-cucumber-framework/actions/workflows/selenium-ci.yml/badge.svg)](https://github.com/khusbhu/selenium-java-bdd-cucumber-framework/actions/workflows/selenium-ci.yml)

![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-green)
![Cucumber](https://img.shields.io/badge/BDD-Cucumber-brightgreen)
![TestNG](https://img.shields.io/badge/TestNG-Testing-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red)

## Overview

A personal learning and portfolio project demonstrating a reusable Selenium WebDriver automation framework using Java, Cucumber BDD, TestNG and Maven. The framework separates business scenarios, page objects, browser management, configuration and test data to improve maintainability and scalability.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver | Browser automation |
| Cucumber | Behavior-driven development |
| TestNG | Test execution, assertions and parallel execution |
| Maven | Build and dependency management |
| PicoContainer | Scenario-level dependency injection |
| Log4j2 | Execution logging |
| Extent Reports | HTML reporting |
| Jackson | JSON test data |
| Apache POI | Excel test data |
| Apache Commons CSV | CSV test data |
| Git and GitHub | Version control and portfolio hosting |
| GitHub Actions | CI/CD and automated test execution |
| IntelliJ IDEA | Development environment |

## Applications Under Test

- [SauceDemo](https://www.saucedemo.com/) — e-commerce workflows.
- [The Internet](https://the-internet.herokuapp.com/) — advanced browser interactions.

Only public demonstration applications and synthetic test data are used in this project.

## Framework Features

- Behavior-driven scenarios using Gherkin.
- Page Object Model and reusable BasePage.
- Centralized browser initialization and cleanup.
- Chrome, Firefox and Edge support.
- Headed and headless execution.
- Scenario-scoped WebDriver and test data using PicoContainer.
- Parallel scenario execution using TestNG DataProvider.
- Environment-specific configuration and Maven profiles.
- JSON, Excel and CSV data-driven testing.
- Explicit waits and reusable Selenium utilities.
- Failure screenshots, execution logs and HTML reports.
- Utility and configuration unit tests.
- GitHub Actions smoke, scheduled regression and cross-browser workflows.
- Automated report artifact collection.

## Framework Architecture

```mermaid
flowchart TD
    A[Maven profiles] --> B[TestNG Cucumber runner]
    B --> C[Gherkin feature files]
    C --> D[Step definitions]
    B --> E[Cucumber hooks]
    D --> F[Scenario context]
    E --> F
    F --> G[Driver factory]
    F --> H[Page object manager]
    H --> I[Page objects and BasePage]
    I --> J[Reusable Selenium utilities]
    G --> K[Browser]
    J --> K
    D --> L[Test data manager]
    L --> M[JSON / Excel / CSV]
    B --> N[Cucumber and Extent reports]
    E --> O[Screenshots and logs]
```

## Project Structure

```text
selenium-java-bdd-cucumber-framework/
├── .github/
│   └── workflows/
│       ├── selenium-ci.yml
│       ├── scheduled-regression.yml
│       └── cross-browser.yml
├── src/
│   ├── main/java/com/automation/
│   │   ├── factory/          # Browser lifecycle management
│   │   ├── managers/         # Page object management
│   │   ├── models/           # Test data models
│   │   ├── pages/            # Page objects and BasePage
│   │   └── utils/            # Configuration, waits and utilities
│   └── test/
│       ├── java/com/automation/
│       │   ├── context/      # Scenario-specific state
│       │   ├── hooks/        # Setup, teardown and screenshots
│       │   ├── managers/     # External test data management
│       │   ├── runners/      # Cucumber TestNG runner
│       │   ├── stepdefinitions/
│       │   └── unit/         # Utility and configuration tests
│       └── resources/
│           ├── config/       # Environment properties
│           ├── features/     # Gherkin scenarios
│           ├── testdata/     # JSON, Excel, CSV and upload files
│           ├── extent.properties
│           └── log4j2.xml
├── target/                  # Generated output (ignored by Git)
├── .gitignore
├── pom.xml
└── README.md
```

## Design Patterns and Principles

| Pattern or principle | Implementation |
|---|---|
| Page Object Model | Encapsulates locators and page actions |
| Factory | Centralizes WebDriver creation |
| Dependency injection | PicoContainer shares scenario-scoped objects |
| Lazy initialization | PageObjectManager creates pages when required |
| Encapsulation | Page objects and models expose controlled methods |
| Separation of concerns | Test logic, browser actions, data and configuration remain separate |
| DRY | Shared waits, file readers and browser utilities |

## Test Coverage

| Module | Coverage |
|---|---|
| Login | Valid, invalid, locked-out and empty credentials |
| Products | Product details, prices, sorting and inventory validation |
| Cart | Add/remove items, quantities, prices and cart badge |
| Checkout | Mandatory fields, order summary, subtotal, tax and total |
| End-to-end | Login through successful order confirmation |
| External data | JSON, Excel and CSV customer information |
| Advanced interactions | Alerts, frames, windows, uploads, web tables, keyboard and mouse actions, dynamic loading |
| Experimental | Drag and drop and Shadow DOM practice scenarios |
| Unit tests | Configuration and external data utilities |

## Prerequisites

- JDK 21
- Apache Maven (standalone or IntelliJ bundled Maven)
- Git
- IntelliJ IDEA or another Java IDE
- Chrome, Firefox or Edge installed for the selected browser profile
- Internet access to download dependencies and reach practice applications

Selenium Manager can resolve compatible browser drivers when supported by the environment.

## Getting Started

Clone the repository:

```bash
git clone https://github.com/khusbhu/selenium-java-bdd-cucumber-framework.git
cd selenium-java-bdd-cucumber-framework
```

Open `pom.xml` as a Maven project in IntelliJ, select JDK 21 and reload Maven dependencies.

Verify compilation:

```bash
mvn clean test-compile
```

> In IntelliJ's Maven Run Configuration command field, omit the `mvn` prefix. For example, enter `clean test-compile`. Terminal commands require Maven to be available on PATH.

## Maven Profiles

| Category | Profiles |
|---|---|
| Environment | `qa`, `uat`, `staging` |
| Browser | `chrome`, `firefox`, `edge` |
| Test suite | `smoke`, `regression`, `e2e`, `all-tests` |
| Browser mode | `headed`, `headless` |
| Execution | `sequential`, `parallel` |

Select one profile per category. Environment profiles demonstrate configuration switching; they do not imply access to separate commercial QA, UAT or staging deployments.

## Test Execution

### Smoke tests

```bash
mvn clean test -Dtest=TestRunner -Pqa,chrome,smoke,sequential
```

### Parallel regression

```bash
mvn clean test -Dtest=TestRunner -Pqa,chrome,regression,parallel
```

### Headless execution

```bash
mvn clean test -Dtest=TestRunner -Pqa,chrome,regression,headless
```

### Cross-browser execution

```bash
mvn clean test -Dtest=TestRunner -Pqa,firefox,smoke
mvn clean test -Dtest=TestRunner -Pqa,edge,smoke
```

### End-to-end tests

```bash
mvn clean test -Dtest=TestRunner -Pqa,chrome,e2e
```

### Custom parallel thread count

```bash
mvn clean test -Dtest=TestRunner -Pqa,chrome,regression -Dthread.count=3
```

### Advanced interactions

```bash
mvn clean test -Dtest=TestRunner '-Dcucumber.filter.tags=@Advanced and not @Experimental'
```

### Utility unit tests

```bash
mvn clean test -Dtest=ConfigReaderTest,TestDataManagerTest
```

### Complete stable suite

```bash
mvn clean test
```

### Include experimental scenarios

```bash
mvn clean test -Dtest=TestRunner -Pall-tests
```

## Configuration Management

Environment properties are stored under `src/test/resources/config/`. Maven profiles and runtime system properties control the selected environment, browser, headless mode, tags and thread count.

| Property | Default from Day 14 POM |
|---|---|
| `env` | `qa` |
| `browser` | `chrome` |
| `headless` | `false` |
| `thread.count` | `3` |
| `cucumber.filter.tags` | `not @Experimental` |

## Parallel Execution

TestNG DataProvider parallel execution is combined with PicoContainer scenario-level dependency injection. Each scenario owns its browser lifecycle, page objects and mutable test data. Screenshots use unique filenames to avoid collisions.

The sequential profile uses one DataProvider thread. The parallel profile uses three threads by default. Run different Maven browser invocations separately to avoid overwriting shared report directories.

## Data-Driven Testing

Test data is maintained separately from step definitions and page objects.

| Format | Resource | Reader |
|---|---|---|
| JSON | `customers.json` | Jackson |
| Excel | `customers.xlsx` | Apache POI |
| CSV | `customers.csv` | Apache Commons CSV |

The TestDataManager retrieves customer records by data key and converts them into reusable Customer objects. Postal codes are treated as strings to preserve leading zeros.

## Example BDD Scenario

```gherkin
@Smoke @Regression
Scenario: Successful login with valid credentials
  Given the user is on the SauceDemo login page
  When the user logs in with username "standard_user" and password "secret_sauce"
  Then the products page should be displayed
```

These are public SauceDemo demonstration credentials, not private account credentials.

## Reporting and Logging

| Output | Location |
|---|---|
| Extent Spark report | `target/extent-reports/Spark.html` |
| Cucumber HTML report | `target/cucumber-reports/cucumber.html` |
| Cucumber JSON report | `target/cucumber-reports/cucumber.json` |
| Surefire test results | `target/surefire-reports/` |
| Failure screenshots | `target/screenshots/` |
| Execution logs | `target/logs/automation.log` |

Cucumber hooks initialize browser sessions, capture failure evidence and perform browser cleanup. Generated reports are not committed to Git. Maven `clean` removes previous build output.

## CI/CD Integration

GitHub Actions workflows are configured for automated smoke testing, scheduled regression and cross-browser execution.

[View GitHub Actions workflow runs](https://github.com/khusbhu/selenium-java-bdd-cucumber-framework/actions)

| Workflow | Trigger | Test suite | Threads per job |
|---|---|---|---|
| `selenium-ci.yml` | Push to main, pull request targeting main, manual | Unit tests and Chrome smoke | 2 for smoke |
| `scheduled-regression.yml` | Daily at 6 AM IST, manual | Chrome regression | 3 |
| `cross-browser.yml` | Manual | Chrome, Firefox and Edge smoke | 2 |

### Pipeline Execution

```mermaid
flowchart TD
    A[Workflow trigger] --> B[Ubuntu runner]
    B --> C[Checkout repository]
    C --> D[Setup Java 21 and Maven cache]
    D --> E[Execute selected Maven test suite]
    E --> F[Upload reports and logs]
```

- Headless browser execution on GitHub-hosted Ubuntu runners.
- Maven dependency caching and configurable parallel execution.
- Independent browser matrix jobs with fail-fast disabled.
- Daily regression schedule: `30 0 * * *` (00:30 UTC / 06:00 IST); actual start times may vary.
- Artifact upload attempted even when tests fail.
- Report retention configured for 14 days.

### Manual Execution

Open the repository's Actions tab, select the desired workflow, click **Run workflow**, select `main` and confirm. Inspect job logs and download artifacts from the workflow run summary.

### Workflow Artifacts

| Workflow | Artifact name |
|---|---|
| Smoke | `smoke-test-reports` |
| Regression | `regression-test-reports` |
| Cross-browser | `smoke-reports-chrome`, `smoke-reports-firefox`, `smoke-reports-edge` |

Artifacts contain generated Cucumber and Extent reports, Surefire results, logs and failure screenshots when available. Refer to the live workflow runs for actual execution status.

### Jenkins Integration

Planned: declarative pipeline, parameterized execution and report publishing.

## Security and Maintenance

- Use only synthetic test data and public practice credentials.
- Never commit company code, customer information, secrets or private screenshots.
- Review direct and transitive dependency security advisories regularly.
- Dependency vulnerability remediation and compatibility verification are ongoing; this project does not claim to be production-ready or vulnerability-free.

## Author

**Vijaya Lakshmi**  
QA Automation Analyst

Personal automation framework developed to demonstrate Selenium Java, BDD, test architecture and SDET engineering skills.
