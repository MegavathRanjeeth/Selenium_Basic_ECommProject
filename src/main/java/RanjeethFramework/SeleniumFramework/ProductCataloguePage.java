package RanjeethFramework.SeleniumFramework;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ProductCataloguePage {

    WebDriver driver;
    

    public ProductCataloguePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".col-lg-4")
    List<WebElement> products;

    By productNameText = By.cssSelector("b");
    @FindBy(css=".card-body button:last-of-type")
    WebElement addToCartBtn;

    @FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
    WebElement cartBtn;

    // 🔑 WAIT FOR PRODUCTS BEFORE ACCESSING
    public void waitForProductsToLoad() {
    	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfAllElements(products));
    }

    public void addProductToCart(String productName) {

        waitForProductsToLoad();   // ⭐ CRITICAL FIX

        WebElement prod=products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals("productname")).findFirst().orElse(null);
        
    }

    public void goToCart() {
    	addToCartBtn.click();
    }
    
    public void cardtoadd() {
    	cartBtn.click();
    }
}