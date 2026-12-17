# pw-selenium

A small Selenium 4 + Java + TestNG + Maven framework, built against saucedemo.com.
It's the Selenium partner to my Playwright/TypeScript repo, pw-practice: same app, same tests, two tools.

## What's in it
- Page objects (`pages/`) with explicit waits (`WebDriverWait`), no Thread.sleep
- `BaseTest` opens and closes the browser per test; Selenium Manager handles the driver
- Login tests driven by a TestNG `@DataProvider`
- A screenshot listener that saves a screenshot when a test fails
- Settings (base URL, user) in `config.properties`

## Run
mvn clean test

Needs JDK 21+ and Chrome.
