package RanjeethFramework.SeleniumFramework;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class CartPage {
	
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

	// Cart product titles
    @FindBy(xpath = "//div[@class='cartSection']/h3")
    List<WebElement> cartProducts;

    @FindBy(css = ".totalRow button")
    WebElement checkoutBtn;

    public boolean verifyProductDisplay(String productName) {

    	Boolean match=cartProducts.stream().anyMatch(cardproduct->cardproduct.getText().equals(productName));
		return match;
    }
    

    public void goToCheckout() {
        checkoutBtn.click();
    }
}