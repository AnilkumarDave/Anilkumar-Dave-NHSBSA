# Anilkumar Dave - NHSBSA Technical Exercise

## Overview

This project contains a Functional Acceptance automation test suite for the NHS Jobs Search functionality.

The tests are written from the jobseeker's perspective using Behaviour Driven Development (BDD) with Cucumber, Java 21 and Selenium WebDriver.

Application under test:

https://www.jobs.nhs.uk/candidate/search

## Test Coverage

The automation suite covers the main NHS Jobs search functionality and supporting search behaviour.

### Search Functionality

- Search using different job titles and locations.
- Search with no preferences.
- Search using employer preference.
- Search using non-existing job references and verify the no-results behaviour.
- Search using multiple preferences together.
- Verify behaviour for non-existing job titles.
- Verify behaviour for non-existing job references.

### Distance

- Verify Distance is disabled when no location is entered.
- Verify Distance becomes enabled after entering a location.
- Verify the available Distance options.
- Select representative Distance values.

### Pay Range

- Verify the default Pay Range value.
- Verify all available Pay Range options.
- Select representative low, middle and high Pay Range values.

### Sorting

- Verify the available Sort By options.
- Verify Best Match is selected by default.
- Sort results by Date Posted (newest).
- Verify the displayed publication dates are actually ordered from newest to oldest.

### Search Form Behaviour

- Verify default search form values.
- Verify job title guidance/hint text.
- Clear populated search filters and verify the fields return to their default state.
- Verify advanced search fields are reset after clearing filters.

### Location Suggestions

- Verify a partial valid location displays autocomplete suggestions.
- Select a location from the autocomplete suggestions.
- Verify an invalid location does not display suggestions.

The Cucumber Scenario Outlines use representative test data to exercise different search inputs while avoiding unnecessary duplication.

The complete feature currently executes 30 test cases.

## Technologies Used

- Java 21
- Selenium WebDriver 4.47.0
- Cucumber JVM 7.34.7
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

### Run with the Default Browser

```bash
mvn clean test
```

Chrome is used as the default browser when no browser property is provided.

## BDD Approach

The feature file describes behaviour from the jobseeker's perspective using Given, When and Then steps.

Scenario Outlines are used where the same user behaviour needs to be checked with different representative test data.

Example:

```gherkin
Scenario Outline: Search using job title and location
    When I enter job title "<jobTitle>"
    And I enter location "<location>"
    And I search for jobs
    Then I should see job search results
    And the search results should reflect "<jobTitle>" and "<location>"
```

This keeps the scenarios focused on user behaviour rather than Selenium implementation details.

## Framework Design

The Page Object Model is used to separate page interactions and element locators from the Cucumber step definitions.

The framework is separated into:

- `pages` - page locators and browser interactions.
- `stepdefinitions` - Cucumber steps and assertions.
- `hooks` - browser setup and teardown.
- `runners` - Cucumber/JUnit Platform execution configuration.
- `features` - user-focused BDD scenarios.

This separation improves readability, maintainability and reusability.

## Locator Strategy

Stable locators are preferred where available, including:

- Unique IDs.
- `data-test` attributes.
- Accessibility attributes such as roles where appropriate.

Brittle absolute XPath locators are avoided.

For the dynamic location autocomplete, the suggestion list is located using its listbox/option structure rather than relying on generated numeric suggestion IDs.

## Synchronisation Strategy

Explicit waits are used where elements are dynamically loaded or may not immediately be available.

Examples include:

- Search results.
- Sort controls.
- Location autocomplete suggestions.

Fixed waits such as `Thread.sleep()` are avoided.

## Test Data Strategy

NHS Jobs contains live vacancy data, so test assertions avoid relying on hard-coded vacancy counts.

Representative test data is used through Scenario Outlines to cover different input classes without creating repetitive scenarios.

Negative testing uses deliberately non-existing job titles and job references rather than relying on vacancies that may later expire or change.

## Date Sorting Validation

The newest Date Posted test does more than verify that the dropdown option was selected.

Publication dates displayed in the search results are retrieved from the page, converted into Java `LocalDate` values and compared with a descending sorted copy.

This verifies that the displayed results themselves are ordered from newest to oldest.

## Browser Compatibility

The complete automation suite has been executed successfully against:

- Google Chrome
- Mozilla Firefox

Latest full execution result for each browser:

```text
Tests run: 30
Failures: 0
Errors: 0
Skipped: 0
BUILD SUCCESS
```

The browser is selected at runtime using the Maven `browser` system property.

## Driver Management

The project does not use manually downloaded browser drivers or machine-specific driver paths.

Selenium Manager automatically resolves the appropriate browser driver required by Selenium.

## Test Isolation

A new WebDriver instance is created before each scenario and closed after each scenario using Cucumber hooks.

This helps keep scenarios independent and prevents browser state from one scenario affecting another.

## Notes

Because NHS Jobs is a live application, vacancy data and result counts can change over time.

The suite therefore focuses on validating expected search behaviour rather than hard-coding volatile production data such as exact vacancy counts.

## Author

Anilkumar Dave