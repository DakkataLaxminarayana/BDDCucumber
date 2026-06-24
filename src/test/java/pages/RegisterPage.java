package pages;

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import StepDefinations.Hooks;

public class RegisterPage {
	
public static final String LOWER = "qwertyuioplkjh";
public static final String DIGITS = "0123456789";

WebDriver driver = Hooks.driver;
public static final SecureRandom random = new SecureRandom();
	
	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[text() = 'Register']")
	public WebElement registerLink;
	
	
	@FindBy(xpath = "//input[@value = 'Register']")
	public WebElement registerBtn;
	
	@FindBy(xpath = "//td//span")
	public List<WebElement >registerError;
	
	public void verifyRegErrors() {
		if(this.registerError.size() == 10) {

			for(WebElement ele : this.registerError) {
			System.out.println(ele.getText());
			}
		}else {
			Assert.fail("All fields not gave up the error message check");
		}
	}
	
	@FindBy(xpath = "//td/input[@class= 'input']")
	public List<WebElement> regInputEle;
	
	public String genrateUsername(int length) {
		
		String alphaNumeric =  LOWER + DIGITS;
		StringBuilder userName = new StringBuilder(length);
		
		for(int i =0; i<length; i++) {
			int index = random.nextInt(alphaNumeric.length());
			userName.append(alphaNumeric.charAt(index));
		}
		
		return userName.toString();
	}
	
	public String genRandString(int length) {
		String aplha = LOWER;
		StringBuilder str = new StringBuilder(length);
		for(int i = 0; i<length; i++) {
			int index = random.nextInt(aplha.length());
			str.append(aplha.charAt(index));
		}
		return str.toString();
	}
	
	public String genRandNum(int length) {
		String numeric = DIGITS;
		StringBuilder str = new StringBuilder(length);
		for(int i = 0; i<length; i++) {
			int index = random.nextInt(numeric.length());
			str.append(numeric.charAt(index));
		}
		return numeric.toString();
	}
	
	public void enterCustomerDetailsReg() throws InterruptedException {
		List<String> input = Arrays.asList(this.genRandString(10),this.genRandString(5), this.genRandString(13), this.genRandString(4), this.genRandString(78), this.genRandNum(5), this.genRandNum(10) , this.genrateUsername(5),this.genrateUsername(7), "Lucky@123", "Lucky@123");
		if(input.size() == this.regInputEle.size()) {
			for(int i =0; i<input.size(); i++) {
			this.regInputEle.get(i).sendKeys(input.get(i));
			Thread.sleep(1000);
			}
		}else {
			Assert.fail("Req field values are not avaliable in input");
		}
	}
}
