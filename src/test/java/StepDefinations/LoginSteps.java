package StepDefinations;


import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {
	
	WebDriver driver= Hooks.driver;
	LoginPage loginPage = new LoginPage(driver);
	
	@Given("user is on login page")
	public void user_is_on_login_page() {
		String actLoginTitle = loginPage.actLoginTitle;
	  System.out.println(actLoginTitle);  
	}

	@When("user enter username and password")
	public void user_enter_username_and_password() {
		String userName = loginPage.retTxtFrmEle(loginPage.userNameTxt);
		String password = loginPage.retTxtFrmEle(loginPage.passwordTxt);
		loginPage.userNameTxtBox.sendKeys(userName);
		loginPage.passwordTxtBox.sendKeys(password);
	}

	@When("clicks on login button")
	public void clicks_on_login_button() {
		loginPage.submitBtn.click();
	    
	}

	@Then("user navigated to home page")
	public void user_navigated_to_home_page() throws InterruptedException {
		Thread.sleep(1000);
		System.out.println(driver.getTitle());
		//loginPage.verifyTabs();
	   
	}

}
