package Hooks;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class HooksMethod {
	
	 public static WebDriver driver;

	    @Before
	    public void openApplication() {
	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://webapps.tekstac.com/SeleniumApp2/OrderFood/index.html");
	        System.out.println("Opened Website homepage");
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    @After
	    public void closeApplication() {
//	        driver.quit();
	        System.out.println("Closed browser");
	    }

}
