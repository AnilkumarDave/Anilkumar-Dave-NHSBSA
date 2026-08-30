Feature: NHS Jobs Search Functionality

  As a jobseeker on the NHS Jobs website
  I want to search for jobs using my preferences
  So that I can find relevant and recently posted jobs

  Background:
    Given I am on the NHS Jobs search page


  @ui
  Scenario: Verify default search form values
    When I expand More search options
    Then the What field should display hint text "For example, job title or skills"
    And the Distance dropdown should be disabled
    And the Distance dropdown should have "All locations" selected
    And the Pay Range dropdown should have "Please select" selected


  @ui @distance
  Scenario: Verify available Distance options
    When I enter location "London"
    Then the Distance dropdown should contain:
      | +5 Miles      |
      | +10 Miles     |
      | +20 Miles     |
      | +30 Miles     |
      | +50 Miles     |
      | +100 Miles    |
      | All locations |


  @ui @distance
  Scenario: Distance becomes enabled when a location is entered
    Then the Distance dropdown should be disabled
    When I enter location "London"
    Then the Distance dropdown should be enabled


  @ui @pay-range
  Scenario: Verify available Pay Range options
    When I expand More search options
    Then the Pay Range dropdown should contain:
      | Please select       |
      | £0 to £10,000       |
      | £10,000 to £20,000  |
      | £20,000 to £30,000  |
      | £30,000 to £40,000  |
      | £40,000 to £50,000  |
      | £50,000 to £60,000  |
      | £60,000 to £70,000  |
      | £70,000 to £80,000  |
      | £80,000 to £90,000  |
      | £90,000 to £100,000 |
      | £100,000 plus       |


  @ui @pay-range
  Scenario Outline: Select representative Pay Range values
    When I expand More search options
    And I select "<payRange>" from the Pay Range dropdown
    Then the Pay Range dropdown should have "<payRange>" selected

    Examples:
      | payRange           |
      | £0 to £10,000      |
      | £40,000 to £50,000 |
      | £100,000 plus      |


  @happy @search
  Scenario Outline: Search using job title and location
    When I enter job title "<jobTitle>"
    And I enter location "<location>"
    And I search for jobs
    Then I should see job search results
    And the search results should reflect "<jobTitle>" and "<location>"

    Examples:
      | jobTitle        | location   |
      | Nurse           | London     |
      | Doctor          | Manchester |
      | Administrator   | Birmingham |
      | Physiotherapist | Leeds      |


  @happy @distance
  Scenario Outline: Select different distance preferences
    When I enter location "<location>"
    And I select "<distance>" from the Distance dropdown
    Then the Distance dropdown should have "<distance>" selected

    Examples:
      | location   | distance  |
      | London     | +5 Miles  |
      | London     | +10 Miles |
      | Manchester | +20 Miles |
      | Birmingham | +50 Miles |


  @happy @employer
  Scenario Outline: Search using employer preference
    When I expand More search options
    And I enter employer "<employer>"
    And I search for jobs
    Then I should see job search results

    Examples:
      | employer                         |
      | NHS                              |
      | NHS Business Services Authority |


  @unhappy @job-reference
  Scenario Outline: Search using non-existing job references
    When I expand More search options
    And I enter job reference "<jobReference>"
    And I search for jobs
    Then I should see "No result found"

    Examples:
      | jobReference       |
      | INVALID-REF-999999 |
      | FAKE-REF-123456    |


  @happy @combined-search
  Scenario Outline: Search using multiple preferences
    When I enter job title "<jobTitle>"
    And I enter location "<location>"
    And I select "<distance>" from the Distance dropdown
    And I expand More search options
    And I enter employer "<employer>"
    And I select "<payRange>" from the Pay Range dropdown
    And I search for jobs
    Then I should see job search results

    Examples:
      | jobTitle | location   | distance  | employer | payRange           |
      | Nurse    | London     | +10 Miles | NHS      | £20,000 to £30,000 |
      | Doctor   | Manchester | +20 Miles | NHS      | £30,000 to £40,000 |


  @ui @sorting
  Scenario: Verify available Sort By options
    Given I have searched for "Nurse" jobs in "London"
    Then the Sort By dropdown should contain:
      | Best Match               |
      | Closing Date             |
      | Date Posted (newest)     |
      | Salary lowest to highest |
      | Salary highest to lowest |


  @happy @sorting
  Scenario: Verify Best Match is selected by default
    Given I have searched for "Nurse" jobs in "London"
    Then the Sort By dropdown should have "Best Match" selected


  @happy @sorting
  Scenario: Sort search results by newest Date Posted
    Given I have searched for "Nurse" jobs in "London"
    When I sort the search results by newest date posted
    Then the jobs should be displayed from newest to oldest


  @unhappy @search
  Scenario Outline: Search using non-existing job titles
    When I enter job title "<jobTitle>"
    And I search for jobs
    Then I should see "No result found"

    Examples:
      | jobTitle             |
      | zzzzzzzzzzzzzzzzzzzz |
      | FakeJobTitle999999   |


  @happy @search
  Scenario: Search with no preferences
    When I search for jobs
    Then I should see available job results


  @ui @filters
  Scenario: Clear filters resets the search form
    When I enter job title "Nurse"
    And I enter location "London"
    And I select "+10 Miles" from the Distance dropdown
    And I expand More search options
    And I enter job reference "12345"
    And I enter employer "NHS Trust"
    And I select "£40,000 to £50,000" from the Pay Range dropdown
    And I clear the search filters
    Then the Job Title field should be empty
    And the Location field should be empty
    And the Distance dropdown should be disabled
    And the Distance dropdown should have "All locations" selected
    When I expand More search options
    Then the Job Reference field should be empty
    And the Employer field should be empty
    And the Pay Range dropdown should have "Please select" selected


  @happy @suggestions
  Scenario: Valid partial location displays suggestions
    When I enter location "Lon"
    Then I should see location suggestions containing "Lon"
    When I select "London" from the suggestions
    Then the Location field should contain "London"


  @unhappy @suggestions
  Scenario: Invalid location displays no suggestions
    When I enter location "XYZ1234567"
    Then I should see no location suggestions