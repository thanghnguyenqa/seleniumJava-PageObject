package PageObject.Bai17.Pages;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactory {

	private WebDriver driver;

	// Locator
	@FindBy(xpath = "//div[@class='text-left']//h4") private WebElement headerLogin;
	@FindBy(xpath = "//input[@id='iusername']") private WebElement inputAccount;
	@FindBy(xpath = "//input[@id='ipassword']") private WebElement inputPassword;
	@FindBy(xpath = "//a[@class='text-primary']") private WebElement forgotPassword;
	@FindBy(xpath = "//button[@type='submit']") private WebElement loginButton;

	@FindBy(xpath = "//div[@class='card-body']//h4") private WebElement headerForgotPassord;
	@FindBy(xpath = "//input[@placeholder='Email address']") private WebElement inputEmail;
	@FindBy(xpath = "//span[@class='ladda-label']") private WebElement resetPasswordBtn;
	@FindBy(xpath = "//a[normalize-space()='Click here']") private WebElement rememberPassword;
	@FindBy(xpath = "//div[@class='toast-message']") private WebElement Message;

	@FindBy(xpath = "//h2[@id='swal2-title']") private WebElement titleModal;

	// Function handle login page
	// contructor method
	public LoginPageFactory(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(this.driver, this);
	}

	// verify element
	private boolean checkLoginTitle() {

		String titleLoginPage = driver.getTitle();
		String expectText = "HRM System | Anh Tester Demo";
		return titleLoginPage.equals(expectText);
	}

	public void verifyTitleLoginPage() {

		if (checkLoginTitle() == false) {
			System.out.println("Login page have incorrect title");
		}
	}

	private boolean checkResetTitle() {

		String titleResetPage = driver.getTitle();
		String expectText = "xin_lock_user";
		return titleResetPage.equals(expectText);
	}

	public void verifyTitleResetPage() {

		if (checkResetTitle() == false) {
			System.out.println("Reset password page have incorrect title");
		}
	}

	// message
	public String getData(String elementString) {

		switch (elementString) {
		case "Message":

			elementString = Message.getText();
			break;

		case "Modal":

			elementString = titleModal.getText();
			break;
		}
		return elementString;
	}

	public boolean checkMessage(String expectMsg) {

		return getData("Message").equals(expectMsg);
	}

	// Modal
	public boolean checkModal(String expectMsg) {

		String title = titleModal.getText();
		return title.equals(expectMsg);
	}

	// verify
	public void verifyLoginPage() {

		String expectString = "Welcome to HRM System";
		assertEquals(headerLogin.getText(), expectString);
	}

	public void verifyFogotPassPage() {

		String expectString = "Reset your password";
		assertEquals(headerForgotPassord.getText(), expectString);
	}

	// enter data
	public void enterUsername(String username) {

		assertTrue(inputAccount.isDisplayed(), "Input account isn't displayed");
		inputAccount.sendKeys(username);
	}

	public void enterPassword(String password) {

		assertTrue(inputPassword.isDisplayed(), "Input password isn't displayed");
		inputPassword.sendKeys(password);
	}

	public void enterEmail(String email) {

		assertTrue(inputEmail.isDisplayed(), "Input email isn't displayed");
		inputEmail.sendKeys(email);
	}

	// click element
	public void clickLoginBtn() {

		assertTrue(loginButton.isDisplayed(), "Login button isn't displayed");
		loginButton.click();
	}

	public void clickForgotPassword() {

		assertTrue(forgotPassword.isDisplayed(), "Forgot password isn't displayed");
		forgotPassword.click();
	}

	public void clickReserPassword() {

		assertTrue(resetPasswordBtn.isDisplayed(), "Reset password button isn't displayed");
		rememberPassword.click();
	}

	public void clickRememberPass() {

		assertTrue(rememberPassword.isDisplayed(), "Remember password button isn't displayed");
		rememberPassword.click();
	}

	// Clear data
	private void clearUser_Pass() {

		inputAccount.clear();
		inputPassword.clear();
	}

	// initilize function to use
	public void Login(String username, String password) throws Exception {

		verifyTitleLoginPage();
		clearUser_Pass();
		enterUsername(username);
		enterPassword(password);
		Thread.sleep(500);
		clickLoginBtn();
	}
}
