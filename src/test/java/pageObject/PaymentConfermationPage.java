package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentConfermationPage extends BasePage{
	
	public PaymentConfermationPage(WebDriver driver) {
		super(driver);
	}
	
	
@FindBy (xpath= "//h2[normalize-space()='Order Placed!']")
WebElement txt_orderplaced;


public String verifyOrderPlacedText() {
	try { 
	return (txt_orderplaced.getText());
	} catch (Exception e) {
		return (e.getMessage());
	}
	
	
}

@FindBy (xpath = "//p[normalize-space()='Congratulations! Your order has been confirmed!']")
WebElement txt_orderconfermation;
public String  verifyOrderConfermationText() {

	try {
		return (txt_orderconfermation.getText());
	} catch (Exception e) {
		return (e.getMessage());
	}
	
}


@FindBy (xpath = "//a[normalize-space()='Continue']")
WebElement btn_continue;
public void clickContinue() {
	btn_continue.click();
}

@FindBy (xpath = "//a[@href=\"/download_invoice/400\"]")
WebElement btn_downloadinvoice;
public void clickDownloadInvoice() {
	btn_downloadinvoice.click();
}






}
