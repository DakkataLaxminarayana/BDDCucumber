package StepDefinations;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.RegisterPage;

public class RegisterSteps {
	
	WebDriver driver= Hooks.driver;
	RegisterPage regPage = new RegisterPage(driver);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@Given("user is on login page of paraBank")
	public void user_is_on_login_page_of_para_bank() {
	   if(!driver.getTitle().equals("ParaBank | Welcome | Online Banking")) {
		   Assert.fail("Invalid start page");
	   }else {
		   System.out.println("User in Login page");
	   }
	    
	}
	@When("user click on register link")
	public void user_click_on_register_link() {
		regPage.registerLink.click();
	    
	}
	@Then("user should signing up section get appear")
	public void user_should_signing_up_section_get_appear() {
		wait.until(ExpectedConditions.visibilityOf(regPage.registerBtn));
	    Assert.assertTrue("User in register page", driver.getTitle().equals("ParaBank | Register for Free Online Account Access"));
	    
	}
	@Then("user validate that register the user without providing user data")
	public void user_validate_that_register_the_user_without_providing_user_data() {
		regPage.registerBtn.click();
		regPage.verifyRegErrors();
	    
	}
	@Then("user provide the details of user")
	public void user_provide_the_details_of_user() throws InterruptedException {
		regPage.enterCustomerDetailsReg();
	    
	}
	@When("user click on Register button new user gets created")
	public void user_click_on_register_button_new_user_gets_created() throws InterruptedException {
		regPage.registerBtn.click();
		Thread.sleep(1000);   
	}
}
