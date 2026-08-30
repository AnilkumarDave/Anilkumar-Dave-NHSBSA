package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchPage {

    private final WebDriver driver;

    private static final String SEARCH_URL =
            "https://www.jobs.nhs.uk/candidate/search";

    private final By jobTitleInput =
            By.cssSelector("[data-test='search-jobTitle-input']");

    private final By jobLocationInput =
            By.id("location");

    private final By distanceDropdown =
            By.id("distance");

    private final By moreSearchOptions =
            By.id("searchOptionsBtn");

    private final By jobReferenceInput =
            By.id("jobReference");

    private final By employerInput =
            By.id("employer");

    private final By payRangeDropdown =
            By.id("payRange");

    private final By searchButton =
            By.id("search");

    private final By clearFiltersButton =
            By.id("clearFilters");

    private final By locationSuggestions =
            By.cssSelector("#location__listbox [role='option']");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }


    public void openSearchPage() {
        driver.get(SEARCH_URL);
    }


    public void enterJobTitle(String jobTitle) {
        driver.findElement(jobTitleInput).sendKeys(jobTitle);
    }


    public void enterJobLocation(String location) {
        driver.findElement(jobLocationInput).sendKeys(location);
    }


    public boolean isDistanceEnabled() {
        return driver.findElement(distanceDropdown).isEnabled();
    }


    public void selectDistance(String distance) {
        Select select = new Select(driver.findElement(distanceDropdown));
        select.selectByVisibleText(distance);
    }


    public String getSelectedDistance() {
        Select select = new Select(driver.findElement(distanceDropdown));
        return select.getFirstSelectedOption().getText();
    }


    public List<String> getDistanceOptions() {
        Select select = new Select(driver.findElement(distanceDropdown));

        return select.getOptions()
                .stream()
                .map(WebElement::getText)
                .toList();
    }


    public void clickMoreSearchOptions() {
        driver.findElement(moreSearchOptions).click();
    }


    public void enterJobReference(String jobReference) {
        driver.findElement(jobReferenceInput).sendKeys(jobReference);
    }


    public void enterEmployer(String employer) {
        driver.findElement(employerInput).sendKeys(employer);
    }


    public void selectPayRange(String payRange) {
        Select select = new Select(driver.findElement(payRangeDropdown));
        select.selectByVisibleText(payRange);
    }


    public String getSelectedPayRange() {
        Select select = new Select(driver.findElement(payRangeDropdown));
        return select.getFirstSelectedOption().getText();
    }


    public List<String> getPayRangeOptions() {
        Select select = new Select(driver.findElement(payRangeDropdown));

        return select.getOptions()
                .stream()
                .map(WebElement::getText)
                .toList();
    }


    public void clickSearch() {
        driver.findElement(searchButton).click();
    }

    public String getJobTitleHintText() {
        return driver.findElement(jobTitleInput)
                .getAttribute("aria-label");
    }

    public void clearSearchFilters() {
        driver.findElement(clearFiltersButton).click();
    }



    public String getJobTitleValue() {
        return driver.findElement(jobTitleInput).getAttribute("value");
    }

    public String getLocationValue() {
        return driver.findElement(jobLocationInput).getAttribute("value");
    }

    public String getJobReferenceValue() {
        return driver.findElement(jobReferenceInput).getAttribute("value");
    }

    public String getEmployerValue() {
        return driver.findElement(employerInput).getAttribute("value");
    }

    public List<String> getLocationSuggestions() {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> suggestions = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locationSuggestions)
        );

        return suggestions.stream()
                .map(WebElement::getText)
                .toList();
    }

    public void selectLocationSuggestion(String location) {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> suggestions = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locationSuggestions)
        );

        suggestions.stream()
                .filter(option -> option.getText().equalsIgnoreCase(location))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException(
                                "Location suggestion not found: " + location
                        ))
                .click();
    }

    public boolean hasNoLocationSuggestions() {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        return wait.until(driver ->
                driver.findElements(locationSuggestions).isEmpty()
        );
    }
}