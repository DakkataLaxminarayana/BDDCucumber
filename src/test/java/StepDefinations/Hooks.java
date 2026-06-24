package StepDefinations;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.configRead;

public class Hooks {

	public static WebDriver driver;
	public static Properties prop;
	@Before
	public void setUp() {
		prop = configRead.init_prop();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
	}
	@After
	public void tearDown() {
		
		if(driver != null) {
			driver.quit();
		}
	}
}
