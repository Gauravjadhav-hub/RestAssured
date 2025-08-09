package TestRunner;


import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@Test
@CucumberOptions(
		features = "D:\\Eclipse java\\Learning\\123\\src\\test\\resources\\website.feature",
		glue = {"StepDefination", "Hooks"}
		)
public class WebsiteTestRunner extends AbstractTestNGCucumberTests {

}
