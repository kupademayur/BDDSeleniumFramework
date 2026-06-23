# BDD Selenium Cucumber Framework

## Project Overview

This project is a Behavior Driven Development (BDD) test automation framework developed using Selenium WebDriver, Cucumber, TestNG, and Java.

The framework follows the Page Object Model (POM) design pattern and supports configuration management, reusable utilities, reporting, screenshot capture, and tag-based execution.

---

## Tech Stack

* Java 17
* Maven
* Selenium WebDriver 4
* Cucumber
* TestNG
* WebDriverManager
* Extent Reports
* Cucumber HTML Reports

---

## Framework Features

* Page Object Model (POM)
* Cucumber Feature Files
* Step Definitions
* Hooks (@Before and @After)
* Config Reader Utility
* Driver Factory
* Screenshot Capture on Failure
* Scenario Outline (Data Driven Testing)
* Tag Based Execution (@smoke, @regression)
* Extent Reporting
* Cucumber HTML Reporting

---

## Project Structure

src/test/java

* hooks
* pages
* runners
* stepdefinitions
* utilities

src/test/resources

* config
* features

---

## Test Scenarios

### Valid Login

* Launch Application
* Enter Valid Username
* Enter Valid Password
* Verify Products Page

### Invalid Login

* Launch Application
* Enter Invalid Username
* Enter Password
* Verify Login Failure

---

## Reports

After execution:

* Cucumber Report: target/CucumberReport.html
* Extent Report: test-output/ExtentReport.html

---

## Run Tests

Execute from Eclipse:

Run TestRunner.java as TestNG Test

OR

Execute from command line:

mvn clean test

---

## Author

Mayur
