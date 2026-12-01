package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccoutCreatedPage extends BasePage {

	public AccoutCreatedPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath = "//h2[normalize-space()= 'Account Created!']")
	WebElement txt_accountcreated;
	
	public String verifyAccountCreatedText() {
		try {
			return (txt_accountcreated.getText());
		} catch (Exception e) {
			return (e.getMessage());
			
		}
			
	}
	
	
	
	@FindBy(xpath = "//a[normalize-space()='Continue']")
	WebElement btn_continue;
	
	public void clickContinue() {
		btn_continue.click();
	}

}
