package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends BasePage {

	public PaymentPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath= "//h2[normalize-space()='Payment']")
	WebElement txt_payment;
	public void verifyPaymentText() {
		txt_payment.isDisplayed();
	}
	
	@FindBy(xpath = "//input[@name=\"name_on_card\"])")
	WebElement txt_nameoncard;
	public void enterNameOnCard(String name) {
		txt_nameoncard.sendKeys(name);
	}
	
	@FindBy(xpath = "//input[@name=\"card_number\"]")
	WebElement txt_cardnumber;
	public void enterCardNumber(String cardNumber) {
		txt_cardnumber.sendKeys(cardNumber);
	}
	
	@FindBy(xpath = "//input[@name=\"cvc\"]")
	WebElement txt_cvc;
	public void enterCVC(String cvc) {
		txt_cvc.sendKeys(cvc);
	}
	
	@FindBy(xpath = "//input[@name=\"expiry_month\"]")
	WebElement txt_expirymonth;
	public void enterExpiryMonth(String expiryMonth) {
		txt_expirymonth.sendKeys(expiryMonth);
	}	
	
	@FindBy(xpath = "//input[@name=\"expiry_year\"]")
	WebElement txt_expiryyear;
	public void enterExpiryYear(String expiryYear) {
		txt_expiryyear.sendKeys(expiryYear);
	}
	
	@FindBy(xpath = "//button[@id=\"submit\"]")
	WebElement btn_payandconfirmorder;
	public void clickPayAndConfirmOrder() {
		btn_payandconfirmorder.click();
	}
	
	
	

}
