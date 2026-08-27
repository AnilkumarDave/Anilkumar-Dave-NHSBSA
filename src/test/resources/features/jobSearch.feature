Feature: NHS Jobs Search
    As a jobseeker
    I want to search for a job using my preferences
    So that I can find recently posted jobs

    Scenario: Search for jobs using keyword and location
        Given I am a jobseeker on the NHS Jobs search page
        When I search for "Nurse" jobs in "London"
        Then I should see jobs matching my search preferences

    Scenario: Sort search results by newest date posted
        Given I have searched for "Nurse" jobs in "London"
        When I sort the search results by newest date posted
        Then the newest jobs should be displayed first

    Scenario: Search for a job with no matching results
        Given I am a jobseeker on the NHS Jobs search page
        When I search for "SDET" jobs
        Then I should see that no matching jobs were found