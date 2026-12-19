# Selenium SauceDemo Automation

A beginner-level Selenium WebDriver automation mini-project built using **Java**, **TestNG**, **Maven**, and the **Page Object Model (POM)** design pattern.

## Automated Flow
Test site: [SauceDemo](https://www.saucedemo.com/)

1. Launch Chrome browser (with password manager/breach popup disabled via `ChromeOptions`)
2. Log in using valid demo credentials (`standard_user` / `secret_sauce`)
3. Verify the **Products** page title
4. Add **Sauce Labs Backpack** to the cart
5. Verify the cart badge count updates to `1`

## Tech Stack
* Java
* Selenium WebDriver 4
* TestNG
* Maven
* Page Object Model (POM)

## Project Structure
```text
src/test/java
├── base
│   └── BaseTest.java         # Browser setup and teardown
├── pages
│   ├── LoginPage.java        # Login page locators and actions
│   └── ProductsPage.java     # Products page locators and actions
└── tests
    └── SauceDemoTest.java    # End-to-end TestNG test case
