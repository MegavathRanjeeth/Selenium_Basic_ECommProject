package RanjeethFramewok.Testcomponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import RanjeethFramework.SeleniumFramework.LoginPage;

public class BaseTest {
	WebDriver driver;
	
	public  WebDriver initializeDriver() throws IOException {
		
		//properties class
		
		Properties prod=new Properties();
		FileInputStream fis=new FileInputStream("C:\\Java_And_Selenium2025\\SeleniumFramework\\src\\main\\java\\RanjeethFramewok\\resources\\GlobalData.properties");
		//to convert the GlobalData file in to input stream we use "FileInputStream"
		prod.load(fis);  //we need to send the properties file in the form of input stream
		String BrowserName=prod.getProperty("browser");
		
		if (BrowserName.equalsIgnoreCase("chrome")) {
			
			driver=new ChromeDriver();
		}
		
		else if(BrowserName.equalsIgnoreCase("firefox")){
			
			//FireFox
			
		}else if (BrowserName.equalsIgnoreCase("edge")) {
			
			//Edge
			System.setProperty("webdriver.edge.driver", "edge.exe");
			driver=new EdgeDriver();
			
			
		}
		driver.manage().window().maximize();
		//return driver;
		return driver;
	}
	
	public LoginPage launchApplication() throws IOException {
		driver=initializeDriver();    //first method name in this file ,later it attach in stand alone file 
		LoginPage loginpage=new LoginPage(driver);  // this object are taken from stand alone file , in place we keeping this method name there
		loginpage.goTo();
		return loginpage;
	}

}
