package testCase;

import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.SignInUpPage;
import pageObject.UserProfilePage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC03_LogInDDT extends BaseClass {
	
	
	@Test(dataProvider = "loginData", dataProviderClass = DataProviders.class, groups = {"Regression", "Master"})	
	public void verify_LoginDDT(String username, String password, String exp) throws InterruptedException {
		
		
		
	HomePage homePage = new HomePage(driver);
		homePage.clickSignupLogin();
		logger.info("Clicked on SignUp/Login button");
		
		SignInUpPage signInPage = new SignInUpPage(driver);
		
		signInPage.enterEmail(username);
		logger.info("Entered Email in SignIn Form");
		
		signInPage.enterPassword(password);
		logger.info("Entered Password in SignIn Form");
		
		signInPage.clickLogin();
		logger.info("Clicked on Login button");
		
		
		UserProfilePage userProfilePage = new UserProfilePage(driver);
		
		
		if(userProfilePage.verifyLogoIsDisplayed()) {
			System.out.println("Logo is displayed");
		} else {
			System.out.println("Logo is not displayed");
		}
		logger.info("Verified Logo is displayed");
		
		userProfilePage.clickLogout();
		logger.info("Clicked on Logout button");
		
		
		if(exp.equalsIgnoreCase("Valid")) {
			if(userProfilePage.verifyLogoIsDisplayed()) {
				System.out.println("Logo is displayed");
			} else {
				logger.info("Login Test Failed");
			}
		} else if(exp.equalsIgnoreCase("Invalid")) {
			if(userProfilePage.verifyLogoIsDisplayed()) {
				System.out.println("Logo is displayed");
			} else {
				logger.info("Login Test Passed");
			}
		}
		
		logger.info("********** Ending verify_LoginDDT Test **********");
		
		
	}
		
		
	
	
	
	

}
