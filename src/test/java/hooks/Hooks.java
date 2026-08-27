package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Hooks {
    public static WebDriver driver;

    @Before
    public void setUp(){
        String browser = System.getProperty("browser", "chrome");
        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }else {
            throw new IllegalArgumentException(
                    "Unsupported browser: " + browser
            );
        }
        driver.manage().window().maximize();
    }

    @After
    public void tearDown(){
        if(driver != null){
             driver.quit();
        }
    }
}
