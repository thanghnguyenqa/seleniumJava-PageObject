package PageObject.Bai17.Testcases;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.http.Message;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObject.Bai17.Base.BaseSetup;
import PageObject.Bai17.Pages.LoginPage;

public class LoginTest extends BaseSetup {

	private WebDriver driver;
	public LoginPage loginPage;
	
	@BeforeClass
	public void setupDriver() {
		driver = getDriver();
	}
	
	@Test (priority = 2)
	public void loginTC () throws Exception {
		
		loginPage = new LoginPage(driver);
		Thread.sleep(4000);
		loginPage.Login("admin01", "123456");
		
		assertTrue(loginPage.checkModal("Logged In Successfully."));
	} 
	
	@Test (priority = 1)
	public void loginOtherCaseTC () throws Exception {
		
		loginPage = new LoginPage(driver);
		
		//short pass
		loginPage.Login("admin01", "123");
		assertTrue(loginPage.checkMessage("Your password is too short, minimum 6 characters required."));
		
		//wrong credentials
		Thread.sleep(4000);
		loginPage.Login("admin01", "000000");
		assertTrue(loginPage.checkMessage("Invalid Login Credentials."));	
		
		//empty login infomation
		Thread.sleep(4000);
		loginPage.Login("", "");
		assertTrue(loginPage.checkMessage("The username field is required."));
		
		//empty password
		Thread.sleep(4000);
		loginPage.Login("admin01", "");
		assertTrue(loginPage.checkMessage("The password field is required."));
		
		//empty username
		Thread.sleep(4000);
		loginPage.Login("", "123456");
		assertTrue(loginPage.checkMessage("The username field is required."));
	}
}
