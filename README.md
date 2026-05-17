# AdminPanel Selenium Java Framework

This is a TestNG + Selenium WebDriver framework for the Test Pages admin-style practice site.

## Run

```powershell
mvn test
```

The suite is configured to run 30 real passing test invocations and 2 intentional failing evidence tests. Maven is configured with `testFailureIgnore=true` so the report and screenshots are always produced.

## Outputs

- HTML report: `test-output/advanced-report/AdminPanel-ExtentReport.html`
- Screenshots on failure: `screenshots/`
- TestNG XML suite: `testng.xml`

## Design

- Page Object Model: page classes own locators and actions.
- `ConfigReader` owns environment config.
- `BasePage` owns waits, alert switching, URL navigation, and shared actions.
- `TestListener` owns ExtentReports logging and screenshot capture.
- Test data is externalized under `src/test/resources/testdata`.
