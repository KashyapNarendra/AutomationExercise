package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccoutCreatedPage;
import pageObject.HomePage;
import pageObject.SignInUpPage;
import pageObject.SignUpForm;
import testBase.BaseClass;

public class TC01_Account_Creation extends BaseClass {
	
	@Test (groups = {"Regression", "Master"})
	public void verify_Account_Created() throws InterruptedException {
		logger.info("********** Starting verify_Account_Created Test **********");
	try {	
		HomePage homePage = new HomePage(driver);
		logger.info("Browser Launched");
		
		homePage.clickSignUpLogin();
		logger.info("Clicked on SignUp/Login button");
		
		SignInUpPage signInPage = new SignInUpPage (driver); 
		logger.info("SignUp/Login Page Opened");
		
		logger.info("Providing User details for SignUp");
		signInPage.enterSignupName("Tanuja");
		logger.info("Entered Name in SignUp Form");
		
		signInPage.enterSignupEmail(randomString() + "@kjhasda.com");
		logger.info("Entered Email in SignUp Form");
		
		signInPage.clickSignup();
		logger.info("Clicked on SignUp button");
		
		SignUpForm signUpForm = new SignUpForm(driver);
		logger.info("SignUp Form Opened");
		
		signUpForm.clickMrsRadioButton();
		logger.info("Clicked on Mrs Radio Button");
		
		signUpForm.enterPassword("Tanuja@123");
		logger.info("Entered Password in SignUp Form");
		
		signUpForm.selectDays("28");
		logger.info("Selected Day in SignUp Form");
		
		signUpForm.selectMonths("November");
		logger.info("Selected Month in SignUp Form");
		
		signUpForm.selectYears("1995");
		logger.info("Selected Year in SignUp Form");
		Thread.sleep(5000);
		
		signUpForm.clickNewsletterCheckbox();
		logger.info("Clicked on Newsletter Checkbox");
		
		signUpForm.clickNewsletterCheckbox();
		logger.info("Clicked on Offers Checkbox");
		
		signUpForm.enterFirstName("Tanuja");
		logger.info("Entered First Name in SignUp Form");
		
		signUpForm.enterLastName("Patil");
		logger.info("Entered Last Name in SignUp Form");
		
		signUpForm.enterCompany("Tanuja");
		logger.info("Entered Company in SignUp Form");
		
		signUpForm.enterAddress1("Pune");
		logger.info("Entered Address1 in SignUp Form");
		
		signUpForm.enterAddress2("Pune");
		logger.info("Entered Address2 in SignUp Form");
		Thread.sleep(5000);
		
		signUpForm.selectCountry("Canada");
		logger.info("Selected Country in SignUp Form");
		
		signUpForm.enterState("Maharashtra");
		logger.info("Entered State in SignUp Form");
		
		signUpForm.enterCity("Pune");
		logger.info("Entered City in SignUp Form");
		
		signUpForm.enterZipcode("411001");
		logger.info("Entered Zipcode in SignUp Form");
		
		signUpForm.enterMobileNumber("1234567890");
		logger.info("Entered Mobile Number in SignUp Form");
		
		signUpForm.clickCreateAccount();
		logger.info("Clicked on Create Account button");
		
		AccoutCreatedPage accountCreatedPage = new AccoutCreatedPage(driver);
		String verifyAccountCreatedText = accountCreatedPage.verifyAccountCreatedText();
		logger.info("Account Created Text: " + verifyAccountCreatedText);
		
		System.out.println("Account Created Text: " + verifyAccountCreatedText);
		logger.info("********** Finished_Account_Creation **********");
		
		Assert.assertEquals(accountCreatedPage.verifyAccountCreatedText(), "ACCOUNT CREATED!");
		logger.info("Account Created Text Verified");
		
		accountCreatedPage.clickContinue();
		logger.info("Clicked on Continue button");
		
		
		
	} catch (Exception e) {	
		logger.error("Error occurred in verify_Account_Created Test: " + e.getMessage());
		logger.debug("Debug logs: ", e);
		Assert.fail("Test failed due to exception: " + e.getMessage());
	}
		
		logger.info("********** Finished verify_Account_Created Test **********");
		
		
	
		
}
}