# SauceDemo Web Automation

UI test automation for https://www.saucedemo.com (a practice e-commerce site).

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model

## Test Coverage (10 test cases)
| Module   | Tests | Scenarios |
|----------|-------|-----------|
| Login    | 5     | 1 valid, 4 invalid (DataProvider) |
| Cart     | 3     | Add one product, add two products, remove product |
| Checkout | 2     | Complete order, missing first name |

## Framework Features
- Page Object Model for reusable page classes
- Explicit waits
- Data-driven login tests using TestNG DataProvider
- Screenshot capture on test failure

## How to Run
1. Install JDK 11+, Chrome and Eclipse or IntelliJ.
2. Import as an existing Maven project.
3. Right-click `testng.xml` > Run As > TestNG Suite, or run `mvn test`.

## Author
Renuka Aware
