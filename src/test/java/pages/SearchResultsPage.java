package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchResultsPage {
    private final WebDriver driver;
    private final By searchResultsHeading =By.cssSelector("[data-test='search-result-query']");
    private final By sortByDropdown = By.id("sort");
    private final By publicationDates = By.cssSelector("[data-test='search-result-publicationDate'] strong");
    private final By noResultsTitle = By.id("no-result-title");

    public SearchResultsPage(WebDriver driver){
        this.driver = driver;
    }

    public String getSearchResultsHeading() {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchResultsHeading)
        ).getText();
    }

    public void sortByNewestDatePosted(){
        Select sort = new Select(driver.findElement(sortByDropdown));
        sort.selectByVisibleText("Date Posted (newest)");

    }

    public List<String> getSortByOptions() {
        Select sort = new Select(driver.findElement(sortByDropdown));

        return sort.getOptions()
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    public String getSelectedSortOption() {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement sortElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(sortByDropdown)
        );

        Select sort = new Select(sortElement);

        return sort.getFirstSelectedOption().getText();
    }


    public List<String> getPublicationDates(){
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> dates = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(publicationDates));

        return dates.stream()
                .map(WebElement::getText).toList();
    }

    public String getNoResultsTitle(){
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(noResultsTitle)
                ).getText();
    }
}
