package StepDefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class website {
	
	WebDriver driver = Hooks.HooksMethod.driver;
	
//	@Given("Launch the browser")
//	public void launch_the_browser() {
//		WebDriverManager.chromedriver().setup();
//	    driver = new ChromeDriver();
//	    driver.manage().window().maximize();
//	    
//	    
//	}
//
//	@Given("User navigates to the website")
//	public void user_navigates_to_the_website() {
//	    driver.get("https://webapps.tekstac.com/SeleniumApp2/OrderFood/index.html");
//	}

	@When("User clicks on the {string} link")
	public void user_clicks_on_the_link(String string) {
	    driver.findElement(By.id("contactus")).click();
	}

	@When("^User enters (.*) in the name field$")
	public void user_enters_in_the_name_field(String name) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.name("Name")).sendKeys(name);
	}

	@When("^User enters (.*) in the subject field$")
	public void user_enters_in_the_subject_field(String subject) {
	    driver.findElement(By.name("Subject")).sendKeys(subject);
	}

	@When("^User enters (.*) in the email field$")
	public void user_enters_in_the_email_field(String email) {
		driver.findElement(By.name("Email")).sendKeys(email);
	}

	@When("^User enters (.*) in the message field$")
	public void user_enters_in_the_message_field(String message) {
		driver.findElement(By.name("Message")).sendKeys(message);
	}

	@When("User clicks on the submit button")
	public void user_clicks_on_the_submit_button() {
//		driver.findElement(By.className("btn1")).click();
	}

	@Then("A confirmation message should be displayed")
	public void a_confirmation_message_should_be_displayed() {
	    System.out.println("Message sent");
	}

}
