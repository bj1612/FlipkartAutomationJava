package flipkartpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    private By qtyDropdown = By.xpath("//div[@dir='auto' and text()='Qty: 1']");
    private By qtyTwo = By.xpath("//div[@dir='auto' and normalize-space()='2']");
    private By removeItem = By.xpath("//div[text()='Remove']");
 //   private By emptyCartMessage = By.xpath("//*[contains(text(),'Missing Cart items?')]");

    // Select quantity 2
    public void selectQuantityTwo() {
        driver.findElement(qtyDropdown).click();
        driver.findElement(qtyTwo).click();
    }

    // Click Remove
    public void clickRemove() {
        driver.findElement(removeItem).click();
    }

   
}