package RanjeethFramework.SeleniumFramework;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

public class CheckoutPage {
	WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//input[@type=\"text\"])[5]")
    WebElement emailField;

    @FindBy(css = "input[placeholder='Select Country']")
    WebElement countryInput;
    
    @FindBy(css = ".ta-item:nth-of-type(2)")
    WebElement countryButton;
    
    @FindBy(css = ".btnn.action__submit.ng-star-inserted")
    WebElement PlaceOrder;


   

    public void fillCheckoutDetails(String email) {

        //emailField.sendKeys(email);

        Actions action=new Actions(driver);
		action.sendKeys(countryInput, "india").build().perform();
    }

		
		
		
	public void countrybutton() {
		countryButton.click();
	}
	
	
	public void placeorder() {
		PlaceOrder.click();
	}
        
        
        
    }

 

