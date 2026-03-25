# Nimbus Healthcare Selenium Automation Framework

## Overview
This repository contains the Selenium WebDriver automation framework for the Nimbus Weightwise SPA Application (Next.js), designed to test the chat-style multi-step onboarding flow without page reloads.

## Tech Stack
- **Language**: Java 11+
- **Automation**: Selenium WebDriver 4
- **Test Framework**: TestNG
- **Build Tool**: Maven
- **Design Pattern**: Page Object Model (POM)
- **Data Generator**: JavaFaker

## Project Structure
- `src/test/java/tests/` : Contains test classes mapped to scenarios (Happy Path, Conditional Flow, Validations).
- `src/test/java/pages/` : Contains POM classes with elements and interactions.
- `src/test/java/helpers/` : Wait utility, Webdriver factory, Data generation, and Upload handling.
- `src/test/java/data/` : Constant parameters mapped to `TestData`.
- `src/test/resources/testdata/` : Physical sample assets correctly fetched using System pathways.

## Setup Instructions
1. Clone this repository to your local machine.
2. Ensure you have **Java 11 or higher** installed (`java -version`).
3. Ensure you have **Maven** installed (`mvn -version`).
4. Have the latest version of Chrome installed.

## How to Run Tests
To run all TestNG tests gracefully via surefire, execute the following from the project root:

```bash
mvn clean test
```

## Important SPA Notes
- **Explicit Waits**: This framework strictly avoids `Thread.sleep()` per best practices. It relies heavily on `WaitHelper` utilizing robust `WebDriverWait` explicit conditions.
- **Selector Updating**: Due to the dynamic nature of SPA / Next.js styling (where class names often receive hashed suffixes like `.btn_23x1`), you MUST replace the generated placeholder locators in the `pages/` directory with accurate DevTools data by using specific `data-testid` or stable `aria-labels` once testing against the active localized DOM.
