package RanjeethFramework.SeleniumFramework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneFile1 {

    public static void main(String[] args) throws InterruptedException {

    	ChromeDriver driver=new ChromeDriver();
		String productname="ZARA COAT 3";
		
		
		// 1 Login or landing section
		driver.manage().window().maximize();
		LoginPage loginpage=new LoginPage(driver);
		loginpage.goTo();
		loginpage.loginApplication("ranjeethsingh0206@gmail.com", "Rathod@123");

		
		// 2 Product to card section
		
				ProductCataloguePage productcatlog=new ProductCataloguePage(driver);
				productcatlog.addProductToCart(productname);
				productcatlog.goToCart();
				
				WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-container")));
				Thread.sleep(4000);
				productcatlog.cardtoadd();
				
				
				//3 cart page to check wheather we have selected correct product or not , if correct add it to card
				
				CartPage cartPage = new CartPage(driver);
				Assert.assertTrue(cartPage.verifyProductDisplay(productname));
				cartPage.goToCheckout();
				
				//4 place order section
				CheckoutPage checkpage=new CheckoutPage(driver);
				checkpage.fillCheckoutDetails("ranjeethsingh0206@gmail.com");
				
				
				WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(5));
				wait1.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
				
				checkpage.countrybutton();
				checkpage.placeorder();
			     
				
				//System.out.println(driver.findElement(By.cssSelector(".hero-primary")).getText());
				driver.quit();
				

				

    }
}
		
		
		
		
		

