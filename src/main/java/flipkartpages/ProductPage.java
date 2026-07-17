package flipkartpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    private By addToCartBtn = By.xpath("//div[@style='transform: translateY(0px) scale(1);']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public CartPage clickAddToCart() {

        click(addToCartBtn);
        return new CartPage(driver);
        
        
    }
}