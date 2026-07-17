package flipkartpages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchResultsPage extends BasePage {

    private final By resultsText = By.xpath("//span[contains(text(),'results for')]");
    private final By productCards = By.xpath("//div[@data-id]");
    private final By compareButton = By.xpath("//*[contains(text(),'COMPARE')]");
    private final By productLinks = By.xpath(".//a[@rel='noopener noreferrer']");
    private final By mobile  = By.xpath(".//a[@rel='noopener noreferrer']");
    

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public String getResultsMessage() {
        return getText(resultsText);
    }

    // Get Product Price
    public String getProductPriceByIndex(int index) {

        List<WebElement> cards = driver.findElements(productCards);

        WebElement price = cards.get(index)
                .findElement(By.cssSelector("div._30jeq3"));

        return price.getText();
    }

    // Click Compare Checkbox
    public void clickCompareForProductByIndex(int index) {

        List<WebElement> cards = driver.findElements(productCards);

        WebElement checkbox = cards.get(index)
                .findElement(By.xpath(".//input[@type='checkbox']/following-sibling::div"));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", checkbox);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", checkbox);
    }

    // Verify Checkbox Selected
    public boolean isCompareSelected(int index) {

        List<WebElement> cards = driver.findElements(productCards);

        WebElement checkbox = cards.get(index)
                .findElement(By.xpath(".//input[@type='checkbox']"));

        return checkbox.isSelected();
    }

    // Verify Compare Button Displayed
    public boolean isCompareButtonDisplayed() {
        return driver.findElement(compareButton).isDisplayed();
    }

    // Get Compare Button Text
    public String getCompareButtonText() {
        return driver.findElement(compareButton).getText();
   
    }

    // Click Product
    public ProductPage clickProductByIndex(int index) {

        List<WebElement> cards = driver.findElements(productCards);

        WebElement card = cards.get(index);

        WebElement product = card.findElement(
                By.xpath(".//a[@rel='noopener noreferrer']"));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", product);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", product);

        switchToNewTab();

        return new ProductPage(driver);
    
    }
}