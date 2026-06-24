package pages;


import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import StepDefinations.Hooks;

public class LoginPage {
	WebDriver driver = Hooks.driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	} 
	
	 @FindBy(xpath = "//input[@name = 'username']")
	 public WebElement userNameTxtBox;
	 
	 @FindBy(xpath = "//input[@name = 'password']")
	 public WebElement passwordTxtBox;
	 
	 @FindBy(xpath = "//button/span[text() = 'Login']")
	 public WebElement logInBtn;
	 
	 
}
