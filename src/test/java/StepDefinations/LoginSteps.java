package StepDefinations;


import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {
	
	WebDriver driver= Hooks.driver;
	LoginPage loginPage = new LoginPage(driver);
	
	@When("user enter username and password")
	public void user_enter_username_and_password() {
		String uName = Hooks.prop.getProperty("username");
	    String pWord = Hooks.prop.getProperty("password");
	    loginPage.userNameTxtBox.clear();
	    loginPage.userNameTxtBox.sendKeys(uName);
	    loginPage.passwordTxtBox.clear();
	    loginPage.passwordTxtBox.sendKeys(pWord);
	}
	@Then("user click on login button")
	public void user_click_on_login_button() {
		
		loginPage.logInBtn.click();
	    
	}

}
