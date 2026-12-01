package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UserProfilePage extends BasePage {

	public UserProfilePage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath = "//img[@alt=\"Website for automation practice\"]")
	WebElement img_logo;
	
	public boolean verifyLogoIsDisplayed() {
		return img_logo.isDisplayed();
	}
	
	@FindBy(xpath = "//h2[normalize-space()='Features Items']")
	WebElement txt_featureitems;
	
	public boolean verifyFeatureItemsText() {
		return txt_featureitems.isDisplayed();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Delete Account']")
	WebElement btn_deleteaccount;
	public void clickDeleteAccount() {
		btn_deleteaccount.click();
	}
	
	@FindBy(xpath = "//h2[normalize-space()='Account Deleted!']")
	WebElement txt_accountdeleted;
	public void verifyAccountDeletedText() {
		txt_accountdeleted.isDisplayed();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Continue']")
	WebElement btn_continue;
	public void clickContinue() {
		btn_continue.click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement btn_logout;
	public void clickLogout() {
		btn_logout.click();
	}
	
	@FindBy(xpath = "//h2[normalize-space()='Login to your account']")
	WebElement txt_loginaccount;
	public void verifyLoginAccountText() {
		txt_loginaccount.isDisplayed();
	}
	
	@FindBy (xpath = "//a[@data-product-id=\"2\"][1]")
	WebElement btn_addtocart;
	public void clickAddToCart() {
		btn_addtocart.click();
	}
	@FindBy(xpath = "//button[normalize-space()='Continue Shopping']")
	WebElement btn_continueshopping;
	public void clickContinueShopping() {
		btn_continueshopping.click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='View Cart']")
	WebElement btn_viewcart;
	public void clickViewCart() {
		btn_viewcart.click();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Proceed To Checkout']")
	WebElement btn_proceedtocheckout;
	public void clickProceedToCheckout() {
		btn_proceedtocheckout.click();
	}
	
	@FindBy(xpath= "//h2[normalize-space()='Address Details']")
	WebElement txt_addressdetails;
	public void verifyAddressDetailsText() {
		txt_addressdetails.isDisplayed();
	}
	
	@FindBy(xpath = "//h2[normalize-space()='Review Your Order']")
	WebElement txt_reviewyourorder;
	public void verifyReviewYourOrderText() {
		txt_reviewyourorder.isDisplayed();
	}
	
	@FindBy(xpath = "//a[normalize-space()='Place Order']")
	WebElement btn_placeorder;
	public void clickPlaceOrder() {
		btn_placeorder.click();
	}
}
