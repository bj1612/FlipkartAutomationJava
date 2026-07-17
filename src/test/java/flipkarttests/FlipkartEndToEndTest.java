package flipkarttests;

import flipkartpages.CartPage;
import flipkartpages.HomePage;
import flipkartpages.ProductPage;
import flipkartpages.SearchResultsPage;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class FlipkartEndToEndTest {

    private WebDriver driver;

    @BeforeClass
    public void setUp() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @Test
    public void testFullPurchaseFlow() {

        // Open Flipkart
        HomePage homePage = new HomePage(driver);
        homePage.closeLoginPopup();

        // Search Mobile
        SearchResultsPage searchResultsPage = homePage.searchForProduct("mobile");

        // Verify Search Result
        String resultsMsg = searchResultsPage.getResultsMessage();

        Assert.assertTrue(
                resultsMsg.contains("results for \"mobile\""),
                "Search result message is incorrect.");

        // Select two products for Compare
        searchResultsPage.clickCompareForProductByIndex(2);
        searchResultsPage.clickCompareForProductByIndex(3);

        // Click the 3rd product
        ProductPage productPage = searchResultsPage.clickProductByIndex(2);
        
     // Add to cart
        CartPage cartPage = productPage.clickAddToCart();
        driver.findElement(By.xpath("//a[@title='Cart']")).click();
        cartPage.selectQuantityTwo();
        System.out.println("Items removed successfully");
//        cartPage.getEmptyCartMessage();
        cartPage.clickRemove();
        }
}