package PageObject.Bai17.Pages;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

	private WebDriver driver;

//Locator
	private By headerLogin = By.xpath("//div[@class='text-left']//h4");
	private By inputAccount = By.xpath("//input[@id='iusername']");
	private By inputPassword = By.xpath("//input[@id='ipassword']");
	private By forgotPassword = By.xpath("//a[@class='text-primary']");
	private By loginButton = By.xpath("//button[@type='submit']");

	private By headerForgotPassord = By.xpath("//div[@class='card-body']//h4");
	private By inputEmail = By.xpath("//input[@placeholder='Email address']");
	private By resetPasswordBtn = By.xpath("//span[@class='ladda-label']");
	private By rememberPassword = By.xpath("//a[normalize-space()='Click here']");
	private By Message = By.xpath("//div[@class='toast-message']");

	private By titleModal = By.xpath("//h2[@id='swal2-title']");
//Function handle login page
	// contructor method
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	// verify element
		//title login page
	private String getTilteLoginPage() {

		String titleLoginPage = driver.getTitle();
		return titleLoginPage;
	}

	private boolean checkLoginTitle() {

		String expectText = "HRM System | Anh Tester Demo";
		return getTilteLoginPage().equals(expectText);
	}

	public void verifyTitleLoginPage() {

		if (checkLoginTitle() == false) {
			System.out.println("Login page have incorrect title");
		}
	}

		//title reset page
	private String getTilteResetPage() {

		String titleResetPage = driver.getTitle();
		return titleResetPage;
	}

	private boolean checkResetTitle() {

		String expectText = "xin_lock_user";
		return getTilteResetPage().equals(expectText);
	}

	public void verifyTitleResetPage() {

		if (checkResetTitle() == false) {
			System.out.println("Reset password page have incorrect title");
		}
	}

		//message
	public String getData(String elementString) {
		
		switch (elementString) {
		case "Message":
			
			elementString = driver.findElement(Message).getText();
			break;

		case "Modal":
			
			elementString = driver.findElement(titleModal).getText();
			break;
		}
		return elementString;
	}
	
	public boolean checkMessage(String expectMsg) {
		System.out.println(getData("Message"));
		return getData("Message").equals(expectMsg);
	}
	
		//Modal
	private String getModal() {
		return driver.findElement(titleModal).getText();
	}
	
	public boolean checkModal(String expectMsg) {
		
		return getModal().equals(expectMsg);
	}
	
		//verify
	public void verifyLoginPage() {

		String expectString = "Welcome to HRM System";
		WebElement header = driver.findElement(headerLogin);
		assertEquals(header.getText(), expectString);
	}

	public void verifyFogotPassPage() {

		String expectString = "Reset your password";
		WebElement headerFogotPass = driver.findElement(headerForgotPassord);
		assertEquals(headerFogotPass.getText(), expectString);
	}

	// enter data
	public void enterUsername(String username) {

		WebElement input = driver.findElement(inputAccount);
		assertTrue(input.isDisplayed(), "Input account isn't displayed");
		driver.findElement(inputAccount).sendKeys(username);
	}

	public void enterPassword(String password) {

		WebElement input = driver.findElement(inputPassword);
		assertTrue(input.isDisplayed(), "Input password isn't displayed");
		driver.findElement(inputPassword).sendKeys(password);
	}

	public void enterEmail(String email) {

		WebElement input = driver.findElement(inputEmail);
		assertTrue(input.isDisplayed(), "Input email isn't displayed");
		driver.findElement(inputEmail).sendKeys(email);
	}

	// click element
	public void clickLoginBtn() {

		WebElement loginBtn = driver.findElement(loginButton);
		assertTrue(loginBtn.isDisplayed(), "Login button isn't displayed");
		driver.findElement(loginButton).click();
	}

	public void clickForgotPassword() {

		WebElement input = driver.findElement(forgotPassword);
		assertTrue(input.isDisplayed(), "Forgot password isn't displayed");
		driver.findElement(forgotPassword).click();
	}

	public void clickReserPassword() {

		WebElement resetBtn = driver.findElement(resetPasswordBtn);
		assertTrue(resetBtn.isDisplayed(), "Reset password button isn't displayed");
		driver.findElement(rememberPassword).click();
	}

	public void clickRememberPass() {

		WebElement rememberBtn = driver.findElement(rememberPassword);
		assertTrue(rememberBtn.isDisplayed(), "Remember password button isn't displayed");
		driver.findElement(rememberPassword).click();
	}
	
	//Clear data
	private void clearUser_Pass() {
		
		driver.findElement(inputAccount).clear();
		driver.findElement(inputPassword).clear();
	}
	
	//initilize function to use
	public void Login (String username, String password) throws Exception {
		
		verifyTitleLoginPage();
		clearUser_Pass();
		enterUsername(username);
		enterPassword(password);
		Thread.sleep(500);
		clickLoginBtn();
	}
}
