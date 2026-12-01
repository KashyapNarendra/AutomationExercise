package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage (WebDriver driver)
	{
		super(driver);
	
	}
	
	@FindBy(xpath = "//a[normalize-space()='Signup / Login']")	
	WebElement btn_signuplogin;
	
	public void clickSignUpLogin() {
		btn_signuplogin.click();
	}	
	
	@FindBy(xpath = "//a[normalize-space()='Contact us']")
	WebElement btn_contactus;
	
	public void clickContactUs() {
		btn_contactus.click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Test Cases']")
	WebElement btn_testcases;
	
	public void clickTestCases() {
		btn_testcases.click();
	}
	@FindBy(xpath = "//a[normalize-space()='Products']")
	WebElement btn_products;
	
	public void clickProducts() {
		btn_products.click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Cart']")
	WebElement btn_cart;
	
	public void clickCart() {
		btn_cart.click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Signup / Login']")
	WebElement btn_signup_login;
	
	public void clickSignupLogin() {
		btn_signup_login.click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement btn_logout;
	
	public void clickLogout() {
		btn_logout.click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Delete Account']")
	WebElement btn_deleteaccount;
	
	public void clickDeleteAccount() {
		btn_deleteaccount.click();
	}
	
	
	
	
	
	
}
