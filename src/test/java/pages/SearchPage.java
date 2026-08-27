package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {
    private final WebDriver driver;

    private final String SEARCH_URL = "https://www.jobs.nhs.uk/candidate/search";

    private final By jobTitleInput = By.cssSelector("[data-test='search-jobTitle-input']");

    private final By jobLocationInput = By.id("location");

    private final By jobSearch = By.id("search");



    public SearchPage(WebDriver driver){
        this.driver = driver;
    }

    public void openSearchPage(){
        driver.get(SEARCH_URL);
    }

    public void enterJobTitle(String job){
        driver.findElement(jobTitleInput).sendKeys(job);
    }

    public void enterJobLocation(String location){
        driver.findElement(jobLocationInput).sendKeys(location);
    }

    public void clickSearch(){
        driver.findElement(jobSearch).click();
    }
}
