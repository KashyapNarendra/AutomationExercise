package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignInUpPage extends BasePage {
	
	public SignInUpPage (WebDriver driver) {
		
		super(driver);	
	}
	
	
	@FindBy(xpath = "//h2[normalize-space()= 'Login to your account']")	
	WebElement txt_loginaccount;
	
	public void verifyLoginAccountText() {
		txt_loginaccount.isDisplayed();
	}
	
	@FindBy(xpath = "//input[@data-qa=\"login-email\"]")
	WebElement txt_email;
	
	public void enterEmail(String email) {
		txt_email.sendKeys(email);
	}
	
	@FindBy(xpath = "//input[@data-qa=\"login-password\"]")
	WebElement txt_password;
	
	public void enterPassword(String password) {
		txt_password.sendKeys(password);
	}
	
	@FindBy(xpath = "//button[@type=\"submit\"][1]")
	WebElement btn_login;
	
	public void clickLogin() {
		btn_login.click();
	}	
	
	@FindBy(xpath = "//h2[normalize-space()= 'New User Signup!']")
	WebElement txt_newusersignup;
	
	public void verifyNewUserSignupText() {
		txt_newusersignup.isDisplayed();
	}
	@FindBy(xpath = "//input[@data-qa=\"signup-name\"]")
	WebElement txt_signupname;	
	
	public void enterSignupName(String name) {
		txt_signupname.sendKeys(name);
	}
	
	@FindBy(xpath = "//input[@data-qa=\"signup-email\"]")
	WebElement txt_signupemail;
	
	public void enterSignupEmail(String email) {
		txt_signupemail.sendKeys(email);
	}
	
	@FindBy(xpath = "//button[@data-qa=\"signup-button\"]")
	WebElement btn_signup;
	
	public void clickSignup() {
		btn_signup.click();
	}
	
	
	
	
	
	
	

}
