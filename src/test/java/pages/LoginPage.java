package pages;

import java.time.Duration;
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
	
	 public String actLoginTitle = driver.getTitle();
	 
	 @FindBy(xpath = "//li/br[1]/following-sibling :: b[1]")
	 public WebElement userNameTxt;
	 
	 @FindBy(xpath = "//li/br[1]/following-sibling :: b[2]")
	 public WebElement passwordTxt;
	 
	 public String retTxtFrmEle(WebElement ele) {
		return ele.getText();	 
	 }
	
	 @FindBy(xpath = "//input[@name = 'username']")
	 public WebElement userNameTxtBox;
	 
	 @FindBy(xpath = "//input[@name = 'password']")
	 public WebElement passwordTxtBox;
	 
	 @FindBy(xpath = "//button[@id = 'submit']")
	 public WebElement submitBtn;
	 
	 public void switchToNewWindow() {
		 String currentWindow = driver.getWindowHandle();
		 for( String windowHandle : driver.getWindowHandles()) {
			 if(!currentWindow.contentEquals(windowHandle)) {
				 driver.switchTo().window(currentWindow);
				 break;
			 }
		 }
	 }
	 
	 @FindBy(xpath = "//ul//li//a")
	 public List<WebElement> tabsInDashBoard;
	 
	 public void verifyTabs() throws InterruptedException {
		 for(WebElement ele : tabsInDashBoard) {
			 Thread.sleep(1000);
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].click();", ele);
			Thread.sleep(1000);
		 }
	 }
	 
}
