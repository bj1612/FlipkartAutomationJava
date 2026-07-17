package flipkartpages;

import org.openqa.selenium.By;
import java.time.Duration;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;


public class HomePage extends BasePage {

    private final By closeLoginButton = By.xpath("//span[@role='button']");
    private final By searchInput = By.name("q");

    public HomePage(WebDriver driver) {
        super(driver);
        driver.get("https://www.flipkart.com/");
    }

    public void closeLoginPopup() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.elementToBeClickable(closeLoginButton)).click();
        } catch (TimeoutException e) {
            System.out.println("Login popup did not appear or could not be closed.");
        }
    }

    public SearchResultsPage searchForProduct(String productName) {
        sendKeys(searchInput, productName + Keys.ENTER);
        return new SearchResultsPage(driver);
    }
}
