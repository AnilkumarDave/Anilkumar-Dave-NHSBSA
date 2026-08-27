# Anilkumar Dave - NHSBSA Technical Exercise

## Overview

This project contains a Functional Acceptance automation test suite for the NHS Jobs Search functionality.

The tests are written from the jobseeker's perspective using Behaviour Driven Development (BDD) with Cucumber, Java 21 and Selenium WebDriver.

Application under test:

https://www.jobs.nhs.uk/candidate/search

## Test Coverage

The automation suite covers the following scenarios:

1. Search for jobs using a keyword and location.
2. Sort search results by newest date posted and verify that the displayed job dates are in newest-first order.
3. Search using a non-matching job keyword and verify the no-results message.

## Technologies Used

- Java 21
- Selenium WebDriver
- Cucumber
- JUnit Platform / JUnit Jupiter
- Maven
- Page Object Model (POM)
- Selenium Manager

## Project Structure

```text
src/test/java
├── hooks
│   └── Hooks.java
├── pages
│   ├── SearchPage.java
│   └── SearchResultsPage.java
├── runners
│   └── TestRunner.java
└── stepdefinitions
    └── SearchStepDefinitions.java

src/test/resources
└── features
    └── jobSearch.feature
```

## Prerequisites

The following are required:

- Java 21
- Maven
- Google Chrome and/or Mozilla Firefox

Browser drivers do not need to be downloaded or configured manually. Selenium Manager handles driver management automatically.

## Running the Tests

Open a terminal from the project root.

### Run in Chrome

```bash
mvn clean test -Dbrowser=chrome
```

### Run in Firefox

```bash
mvn clean test -Dbrowser=firefox
```

### Run with the default browser

```bash
mvn clean test
```

Chrome is used as the default browser when no browser property is provided.

## Test Design

The tests use Cucumber to describe the expected behaviour from the jobseeker's perspective.

The Page Object Model is used to separate page interactions and element locators from the Cucumber step definitions. This improves readability, maintainability and reusability.

Stable element locators such as unique IDs and `data-test` attributes are preferred over brittle or complex locators.

Explicit waits are used for dynamic elements where required instead of fixed waits such as `Thread.sleep()`.

The search result count is not asserted because NHS Jobs contains live vacancy data and the number of available jobs can change.

For newest-date sorting, the displayed publication dates are converted to Java `LocalDate` values and compared against a descending sorted copy to verify that the results are displayed newest first.

## Browser Compatibility

The automation suite has been executed successfully against:

- Google Chrome
- Mozilla Firefox

The browser can be selected at runtime using the Maven `browser` system property.

## Driver Management

The project does not use manually downloaded or machine-specific browser driver paths.

Selenium Manager automatically manages the appropriate browser drivers required by Selenium.

## BDD Approach

The feature scenarios are written from the user's perspective using Given, When and Then.

Example:

```gherkin
Scenario: Search for jobs using keyword and location
    Given I am a jobseeker on the NHS Jobs search page
    When I search for "Nurse" jobs in "London"
    Then I should see jobs matching my search preferences
```

This keeps the scenarios focused on user behaviour rather than Selenium implementation details.

## Author

Anilkumar Dave