package PageObject.Bai17.Base;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseSetup {

	private static WebDriver driver;
	
	static String driverPath = "Resources/Drivers/";
	
	public WebDriver getDriver() {
		return driver;
	}
	
	private void setDriver(String browserType, String appURL) {
		switch (browserType) {
		case "chrome":
			driver = initChromeDriver(appURL);
			break;
		case "firefox":
			driver = initFirefoxDriver(appURL); 
			break;
		default:
			System.out.println("Browser: " + browserType + " is invalid, "
					+ "Launching Chrome as browser of choice...");
			driver = initChromeDriver(appURL);
		}
	}
	
	// initialize driver of Chrome 
	@SuppressWarnings("deprecation")
	private static WebDriver initChromeDriver (String appURL) {
		System.out.println("Launching Chrome browser...");
		System.setProperty("webdriver.chrome.driver", driverPath + "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(appURL);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
		return driver;
	}
	
	// initialize driver of Firefox
	@SuppressWarnings("deprecation")
	private static WebDriver initFirefoxDriver (String appURL) {
		System.out.println("Launching Firefox browser...");
		System.setProperty("webdriver.gecko.driver", driverPath + "geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.navigate().to(appURL);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
		return driver;
	}
	
//	private String browserType = "chrome";
//	private String appURL = "https://hrm.anhtester.com/erp/login";
	@Parameters({ "browserType", "appURL" })
	@BeforeClass
		//public void initializeTestBaseSetup () {	
		public void initializeTestBaseSetup (String browserType, String appURL) {	
		try {
			
			setDriver(browserType, appURL);
			
		} catch (Exception e) {
			
			System.out.println("ERROR..." + e.getStackTrace());
		}
	}
	
	@AfterTest
	public void tearDown () throws Exception {
		Thread.sleep(2000);
		driver.quit();
	}
}
