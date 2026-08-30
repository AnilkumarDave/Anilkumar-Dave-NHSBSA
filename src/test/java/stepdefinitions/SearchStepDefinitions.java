package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;
import pages.SearchResultsPage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchStepDefinitions {

    private SearchPage searchPage;
    private SearchResultsPage searchResultsPage;


    // ---------------- SEARCH PAGE ----------------

    @Given("I am on the NHS Jobs search page")
    public void iAmOnTheNHSJobsSearchPage() {
        searchPage = new SearchPage(Hooks.driver);
        searchPage.openSearchPage();
    }


    // ---------------- JOB TITLE ----------------

    @When("I enter job title {string}")
    public void iEnterJobTitle(String jobTitle) {
        searchPage.enterJobTitle(jobTitle);
    }


    // ---------------- LOCATION ----------------

    @When("I enter location {string}")
    public void iEnterLocation(String location) {
        searchPage.enterJobLocation(location);
    }


    // ---------------- SEARCH ----------------

    @When("I search for jobs")
    public void iSearchForJobs() {
        searchPage.clickSearch();
    }


    @Given("I have searched for {string} jobs in {string}")
    public void iHaveSearchedForJobsIn(String job, String location) {
        searchPage.enterJobTitle(job);
        searchPage.enterJobLocation(location);
        searchPage.clickSearch();

        searchResultsPage = new SearchResultsPage(Hooks.driver);
    }

    @Then("I should see job search results")
    public void iShouldSeeJobSearchResults() {
        searchResultsPage = new SearchResultsPage(Hooks.driver);

        String heading = searchResultsPage.getSearchResultsHeading();

        assertFalse(
                heading.isBlank(),
                "Expected search results heading to be displayed"
        );
    }

    @Then("I should see available job results")
    public void iShouldSeeAvailableJobResults() {
        searchResultsPage = new SearchResultsPage(Hooks.driver);

        String heading = searchResultsPage.getSearchResultsHeading();

        assertFalse(
                heading.isBlank(),
                "Expected available job results to be displayed"
        );
    }



    @Then("the search results should reflect {string} and {string}")
    public void theSearchResultsShouldReflect(
            String expectedJobTitle,
            String expectedLocation) {

        searchResultsPage = new SearchResultsPage(Hooks.driver);

        String heading = searchResultsPage.getSearchResultsHeading();

        assertTrue(
                heading.toLowerCase().contains(expectedJobTitle.toLowerCase()),
                "Expected results to contain job title: " + expectedJobTitle +
                        " but found: " + heading
        );

        assertTrue(
                heading.toLowerCase().contains(expectedLocation.toLowerCase()),
                "Expected results to contain location: " + expectedLocation +
                        " but found: " + heading
        );
    }


    // ---------------- DISTANCE ----------------

    @Then("the Distance dropdown should be disabled")
    public void theDistanceDropdownShouldBeDisabled() {
        assertFalse(searchPage.isDistanceEnabled());
    }


    @Then("the Distance dropdown should be enabled")
    public void theDistanceDropdownShouldBeEnabled() {
        assertTrue(searchPage.isDistanceEnabled());
    }


    @When("I select {string} from the Distance dropdown")
    public void iSelectFromTheDistanceDropdown(String distance) {
        searchPage.selectDistance(distance);
    }


    @Then("the Distance dropdown should have {string} selected")
    public void theDistanceDropdownShouldHaveSelected(String expectedDistance) {

        String actualDistance =
                searchPage.getSelectedDistance();

        assertEquals(expectedDistance, actualDistance);
    }


    @Then("the Distance dropdown should contain:")
    public void theDistanceDropdownShouldContain(List<String> expectedOptions) {

        List<String> actualOptions =
                searchPage.getDistanceOptions();

        assertEquals(expectedOptions, actualOptions);
    }


    // ---------------- MORE SEARCH OPTIONS ----------------

    @When("I expand More search options")
    public void iExpandMoreSearchOptions() {
        searchPage.clickMoreSearchOptions();
    }

    @When("I enter employer {string}")
    public void iEnterEmployer(String employer) {
        searchPage.enterEmployer(employer);
    }

    @Then("the What field should display hint text {string}")
    public void theWhatFieldShouldDisplayHintText(String expectedHint) {
        String actualHint = searchPage.getJobTitleHintText();

        assertTrue(
                actualHint.contains(expectedHint),
                "Expected hint text: " + expectedHint + " but found: " + actualHint
        );
    }

    @When("I enter job reference {string}")
    public void iEnterJobReference(String jobReference) {
        searchPage.enterJobReference(jobReference);
    }

    @Then("I should see {string}")
    public void iShouldSee(String expectedMessage) {
        searchResultsPage = new SearchResultsPage(Hooks.driver);

        String actualMessage = searchResultsPage.getNoResultsTitle();

        assertEquals(expectedMessage, actualMessage);
    }

    @When("I clear the search filters")
    public void iClearTheSearchFilters() {
        searchPage.clearSearchFilters();
    }

    @Then("the Job Title field should be empty")
    public void theJobTitleFieldShouldBeEmpty() {
        assertTrue(searchPage.getJobTitleValue().isEmpty());
    }

    @Then("the Location field should be empty")
    public void theLocationFieldShouldBeEmpty() {
        assertTrue(searchPage.getLocationValue().isEmpty());
    }

    @Then("the Job Reference field should be empty")
    public void theJobReferenceFieldShouldBeEmpty() {
        assertTrue(searchPage.getJobReferenceValue().isEmpty());
    }

    @Then("the Employer field should be empty")
    public void theEmployerFieldShouldBeEmpty() {
        assertTrue(searchPage.getEmployerValue().isEmpty());
    }


    // ---------------- PAY RANGE ----------------

    @Then("the Pay Range dropdown should contain:")
    public void thePayRangeDropdownShouldContain(List<String> expectedOptions) {
        assertEquals(expectedOptions, searchPage.getPayRangeOptions());
    }

    @When("I select {string} from the Pay Range dropdown")
    public void iSelectFromThePayRangeDropdown(String payRange) {
        searchPage.selectPayRange(payRange);
    }

    @Then("the Pay Range dropdown should have {string} selected")
    public void thePayRangeDropdownShouldHaveSelected(String expectedPayRange) {
        assertEquals(expectedPayRange, searchPage.getSelectedPayRange());
    }


  // ---------------- SORTING ----------------

    @When("I sort the search results by newest date posted")
    public void iSortTheSearchResultsByNewestDatePosted() {

        searchResultsPage =
                new SearchResultsPage(Hooks.driver);

        searchResultsPage.sortByNewestDatePosted();
    }


    @Then("the jobs should be displayed from newest to oldest")
    public void theJobsShouldBeDisplayedFromNewestToOldest() {

        List<String> dateTexts =
                searchResultsPage.getPublicationDates();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("d MMMM yyyy");

        List<LocalDate> actualDates =
                dateTexts.stream()
                        .map(date ->
                                LocalDate.parse(date, formatter))
                        .toList();

        List<LocalDate> expectedDates =
                new ArrayList<>(actualDates);

        expectedDates.sort(
                Comparator.reverseOrder()
        );

        assertEquals(expectedDates, actualDates);
    }

    @Then("the Sort By dropdown should contain:")
    public void theSortByDropdownShouldContain(List<String> expectedOptions) {
        searchResultsPage = new SearchResultsPage(Hooks.driver);

        List<String> actualOptions = searchResultsPage.getSortByOptions();

        assertEquals(expectedOptions, actualOptions);
    }

    @Then("the Sort By dropdown should have {string} selected")
    public void theSortByDropdownShouldHaveSelected(String expectedOption) {
        searchResultsPage = new SearchResultsPage(Hooks.driver);

        String actualOption = searchResultsPage.getSelectedSortOption();

        assertEquals(expectedOption, actualOption);
    }

    @Then("I should see location suggestions containing {string}")
    public void iShouldSeeLocationSuggestionsContaining(String expectedText) {

        List<String> suggestions = searchPage.getLocationSuggestions();

        boolean found = suggestions.stream()
                .anyMatch(suggestion ->
                        suggestion.toLowerCase()
                                .contains(expectedText.toLowerCase()));

        assertTrue(
                found,
                "Expected location suggestions containing: " + expectedText
        );
    }

    @Then("I should see no location suggestions")
    public void iShouldSeeNoLocationSuggestions() {
        assertTrue(
                searchPage.hasNoLocationSuggestions(),
                "Expected no location suggestions to be displayed"
        );
    }
    @When("I select {string} from the suggestions")
    public void iSelectFromTheSuggestions(String location) {
        searchPage.selectLocationSuggestion(location);
    }
    @Then("the Location field should contain {string}")
    public void theLocationFieldShouldContain(String expectedLocation) {

        String actualLocation = searchPage.getLocationValue();

        assertTrue(
                actualLocation.toLowerCase()
                        .contains(expectedLocation.toLowerCase()),
                "Expected location field to contain: " + expectedLocation +
                        " but found: " + actualLocation
        );
    }
}