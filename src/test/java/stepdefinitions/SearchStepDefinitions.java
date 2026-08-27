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
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchStepDefinitions {

    private SearchPage searchPage;
    private SearchResultsPage searchResultsPage;

    private String searchedJob;
    private String searchedLocation;

    @Given("I am a jobseeker on the NHS Jobs search page")
    public void iAmAJobseekerOnTheNHSJobsSearchPage(){
        searchPage = new SearchPage(Hooks.driver);
        searchPage.openSearchPage();
    }

    @When("I search for {string} jobs in {string}")
    public void iSearchForJobsIn(String job, String location){
        searchedJob = job;
        searchedLocation = location;

        searchPage.enterJobTitle(job);
        searchPage.enterJobLocation(location);
        searchPage.clickSearch();
    }

    @Then("I should see jobs matching my search preferences")
    public void iShouldSeeJobsMatchingMySearchPreferences(){
        searchResultsPage = new SearchResultsPage(Hooks.driver);

        String heading = searchResultsPage.getSearchResultsHeading();

        assertTrue(heading.contains("jobs found"));
        assertTrue(heading.contains(searchedJob));
        assertTrue(heading.contains(searchedLocation));
    }

    @Given("I have searched for {string} jobs in {string}")
    public void iHaveSearchedForJobsIn(String job, String location){
        searchForJobs(job, location);
    }

    @When("I sort the search results by newest date posted")
    public void iSortTheSearchResultsByNewestDatePosted(){
        searchResultsPage = new SearchResultsPage(Hooks.driver);
        searchResultsPage.sortByNewestDatePosted();
    }
    @Then("the newest jobs should be displayed first")
    public void theNewestJobsShouldBeDisplayedFirst(){
        List<String> dateTexts = searchResultsPage.getPublicationDates();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("d MMMM yyyy");

        List<LocalDate> actualDates = dateTexts.stream()
                .map(date->LocalDate.parse(date,formatter))
                .toList();

        List<LocalDate> expectedDates =
                new ArrayList<>(actualDates);

        expectedDates.sort(Comparator.reverseOrder());

        assertEquals(expectedDates, actualDates);
    }

    @When("I search for {string} jobs")
    public void iSearchForJobs(String job){
        searchPage.enterJobTitle(job);
        searchPage.clickSearch();
    }

    @Then("I should see that no matching jobs were found")
    public void iShouldSeeThatNoMatchingJobsWereFound(){
        searchResultsPage = new SearchResultsPage(Hooks.driver);

        String noResultMessage =
                searchResultsPage.getNoResultsTitle();

        assertEquals("No result found", noResultMessage);
    }

    private void searchForJobs(String job, String location){
        searchPage = new SearchPage(Hooks.driver);
        searchPage.openSearchPage();
        searchPage.enterJobTitle(job);
        searchPage.enterJobLocation(location);
        searchPage.clickSearch();
    }
}
