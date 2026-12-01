package testCase;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.SignInUpPage;
import pageObject.UserProfilePage;
import testBase.BaseClass;

public class TC02_TestLogIn extends BaseClass {
	
	
	
	@Test (groups = {"Sanity", "Master"})
	public void testLoginFunction() throws InterruptedException {
		
		HomePage homePage = new HomePage(driver);
		homePage.clickSignupLogin();
		logger.info("Clicked on SignUp/Login button");
		
		SignInUpPage signInPage = new SignInUpPage(driver);
		signInPage.enterEmail(prop.getProperty("Email"));
		logger.info("Entered Email in SignIn Form");
		signInPage.enterPassword(prop.getProperty("Password"));
		logger.info("Entered Password in SignIn Form");
		signInPage.clickLogin();
		logger.info("Clicked on Login button");
		
		
		UserProfilePage userProfilePage = new UserProfilePage(driver);
		Thread.sleep(3000);
		
		
		if(userProfilePage.verifyLogoIsDisplayed()) {
			System.out.println("Logo is displayed");
		} else {
			System.out.println("Logo is not displayed");
		}
		logger.info("Verified Logo is displayed");
		
		userProfilePage.clickLogout();
		logger.info("Clicked on Logout button");
		
		
		
		
		
		
		
		
		
	}
	
	


}
