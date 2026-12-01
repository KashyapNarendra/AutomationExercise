package testCase;

import org.testng.Assert;

import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.SignInUpPage;
import pageObject.SignUpForm;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC05_Account_CreationDDT2 extends BaseClass {
	
	@Test (dataProvider = "createAccountData", dataProviderClass = DataProviders.class, groups = {"Regression", "Master"})
	public void verify_Account_Create(String name, String password, String day,String month, String year, String firstname,
					String lastname, String company, String add1, String add2, String country, String state, String city, String zip, String mobile) 
							throws InterruptedException {
		logger.info("********** Starting verify_Account_Created Test **********");
	try {	
		HomePage homePage = new HomePage(driver);
		logger.info("Browser Launched");
		
		homePage.clickSignUpLogin();
		logger.info("Clicked on SignUp/Login button");
		
		SignInUpPage signInPage = new SignInUpPage (driver); 
		logger.info("SignUp/Login Page Opened");
		
		logger.info("Providing User details for SignUp");
		signInPage.enterSignupName(name);
		logger.info("Entered Name in SignUp Form");
		
		signInPage.enterSignupEmail(randomString() + "@kjhasda.com");
		logger.info("Entered Email in SignUp Form");
		
		signInPage.clickSignup();
		logger.info("Clicked on SignUp button");
		
		SignUpForm signUpForm = new SignUpForm(driver);
		logger.info("SignUp Form Opened");
		
		signUpForm.clickMrsRadioButton();
		logger.info("Clicked on Mrs Radio Button");
		
		signUpForm.enterPassword(password);
		logger.info("Entered Password in SignUp Form");
		
		signUpForm.selectDays(day);
		logger.info("Selected Day in SignUp Form");
		
		signUpForm.selectMonths(month);
		logger.info("Selected Month in SignUp Form");
		
		signUpForm.selectYears(year);
		logger.info("Selected Year in SignUp Form");
		Thread.sleep(5000);
		
		signUpForm.clickNewsletterCheckbox();
		logger.info("Clicked on Newsletter Checkbox");
		
		signUpForm.clickNewsletterCheckbox();
		logger.info("Clicked on Offers Checkbox");
		
		signUpForm.enterFirstName(firstname);
		logger.info("Entered First Name in SignUp Form");
		
		signUpForm.enterLastName(lastname);
		logger.info("Entered Last Name in SignUp Form");
		
		signUpForm.enterCompany(company);
		logger.info("Entered Company in SignUp Form");
		
		signUpForm.enterAddress1(add1);
		logger.info("Entered Address1 in SignUp Form");
		
		signUpForm.enterAddress2(add2);
		logger.info("Entered Address2 in SignUp Form");
		Thread.sleep(5000);
		
		signUpForm.selectCountry(country);
		logger.info("Selected Country in SignUp Form");
		
		signUpForm.enterState(state);
		logger.info("Entered State in SignUp Form");
		
		signUpForm.enterCity(city);
		logger.info("Entered City in SignUp Form");
		
		signUpForm.enterZipcode(zip);
		logger.info("Entered Zipcode in SignUp Form");
		
		signUpForm.enterMobileNumber(mobile);
		logger.info("Entered Mobile Number in SignUp Form");
		
		signUpForm.clickCreateAccount();
		logger.info("Clicked on Create Account button");
		
		
		
	} catch (Exception e) {	
		logger.error("Error occurred in verify_Account_Created Test: " + e.getMessage());
		logger.debug("Debug logs: ", e);
		Assert.fail("Test failed due to exception: " + e.getMessage());
	}
		
		logger.info("********** Finished verify_Account_Created Test **********");
		
		
	
		
}
}