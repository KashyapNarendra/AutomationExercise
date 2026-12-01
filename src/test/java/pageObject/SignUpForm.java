package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class SignUpForm extends BasePage {

	public SignUpForm(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath = "//h2[normalize-space()= 'Enter Account Information']")
	WebElement txt_enteraccountinfo;
	
	public void verifyEnterAccountInfoText() {
		txt_enteraccountinfo.isDisplayed();
	}
	
	@FindBy(xpath = "//input[@id=\"id_gender1\"]")
	WebElement rbtn_mr;
	
	public void clickMrRadioButton() {
		rbtn_mr.click();
	}
	
	@FindBy(xpath = "//input[@id=\"id_gender2\"]")
	WebElement rbtn_mrs;
	
	public void clickMrsRadioButton() {
		rbtn_mrs.click();
	}
	
	@FindBy(xpath = "//input[@id=\"password\"]")
	WebElement txt_password;
	
	public void enterPassword(String password) {
		txt_password.sendKeys(password);
	}
	
	@FindBy(xpath = "//select[@id=\"days\"]")
	WebElement drpdwn_days;
	
	public void selectDays(String days) {
		Select sl = new Select (drpdwn_days);
		sl.selectByVisibleText(days);

		drpdwn_days.sendKeys(days);
	}
	
	@FindBy(xpath = "//select[@id=\"months\"]")
	WebElement drpdwn_months;
	
	public void selectMonths(String months) {
		Select s2 = new Select (drpdwn_months);
		drpdwn_months.sendKeys(months);
	}

	
	@FindBy(xpath = "//select[@id=\"years\"]")
	WebElement drpdwn_years;
	
	public void selectYears(String years) {
		Select s3 = new Select (drpdwn_years);
		s3.selectByVisibleText(years);
		drpdwn_years.sendKeys(years);
	}
	
	@FindBy(xpath = "//input[@id=\"newsletter\"]")
	WebElement chkbox_newsletter;
	
	public void clickNewsletterCheckbox() {
		chkbox_newsletter.click();
	}
	
	@FindBy(xpath = "//input[@id=\"optin\"]")
	WebElement chkbox_optin;
	
	public void clickOptinCheckbox() {
		chkbox_optin.click();
	}
	
	
	@FindBy(xpath = "//input[@id=\"first_name\"]")
	WebElement txt_firstname;
	
	public void enterFirstName(String firstname) {
		txt_firstname.sendKeys(firstname);
	}
	
	@FindBy(xpath = "//input[@id=\"last_name\"]")
	WebElement txt_lastname;
	
	public void enterLastName(String lastname) {
		txt_lastname.sendKeys(lastname);
	}
	
	@FindBy(xpath = "//input[@id=\"company\"]")
	WebElement txt_company;
	
	public void enterCompany(String company) {
		txt_company.sendKeys(company);
	}
	
	@FindBy(xpath = "//input[@id=\"address1\"]")
	WebElement txt_address1;
	
	public void enterAddress1(String address1) {
		txt_address1.sendKeys(address1);
	}
	
	@FindBy(xpath = "//input[@id=\"address2\"]")
	WebElement txt_address2;
	
	public void enterAddress2(String address2) {
		txt_address2.sendKeys(address2);
	}	
	
	@FindBy(xpath = "//select[@id=\"country\"]")
	WebElement drpdwn_country;
	
	public void selectCountry(String country) {
		Select s5 = new Select (drpdwn_country);
		s5.selectByVisibleText(country);
		drpdwn_country.sendKeys(country);
	}
	
	@FindBy(xpath = "//input[@id=\"state\"]")
	WebElement txt_state;
	
	public void enterState(String state) {
		txt_state.sendKeys(state);
	}
	
	
	@FindBy(xpath = "//input[@id=\"city\"]")
	WebElement txt_city;
	
	public void enterCity(String city) {
		txt_city.sendKeys(city);
	}
	
	@FindBy(xpath = "//input[@id=\"zipcode\"]")
	WebElement txt_zipcode;
	
	public void enterZipcode(String zipcode) {
		txt_zipcode.sendKeys(zipcode);
	}
	
	@FindBy(xpath = "//input[@id=\"mobile_number\"]")
	WebElement txt_mobilenumber;
	
	public void enterMobileNumber(String mobilenumber) {
		txt_mobilenumber.sendKeys(mobilenumber);
	}
	
	@FindBy(xpath = "//button[normalize-space()='Create Account']")
	WebElement btn_createaccount;
	
	public void clickCreateAccount() {
		btn_createaccount.click();
	}
	
	
}
