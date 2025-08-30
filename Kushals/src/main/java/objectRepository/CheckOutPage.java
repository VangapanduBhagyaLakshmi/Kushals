package objectRepository;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CheckOutPage {

    WebDriver driver;

    public CheckOutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "firstName")
    private WebElement firstNameTF;

    @FindBy(name = "lastName")
    private WebElement lastNameTF;

    @FindBy(name = "address1")
    private WebElement addressTF;

    @FindBy(name = "address2")
    private WebElement apartmentTF;

    @FindBy(name = "city")
    private WebElement cityTF;

    @FindBy(name = "zone")
    private WebElement stateDropDown;

    @FindBy(xpath = "//input[@placeholder='PIN code']")
    private WebElement pincodeTF;

    @FindBy(xpath = "//input[@placeholder='Phone']")
    private WebElement phoneNumberTF;
    
   

    @FindBy(xpath = "//p[text()='Cash On Delivery']")
    private WebElement cashOnDeliveryButton;

    @FindBy(id = "checkout-pay-button")
    private WebElement completeOrderButton;

    //  Error message locator for invalid pincode
    @FindBy(xpath = "//p[text()='Enter a valid postal code for Karnataka']")
    private WebElement pincodeErrorMsg;

    // -------- Getters ----------
    public WebElement getFirstNameTF() { 
    	return firstNameTF; 
    	}
    public WebElement getLastNameTF() {
    	return lastNameTF; 
    	}
    public WebElement getAddressTF() { 
    	return addressTF; 
    	}
    public WebElement getApartmentTF() { 
    	return apartmentTF; 
    	}
    public WebElement getCityTF() {
    	return cityTF; 
    	}
    public WebElement getStateDropDown() {
    	return stateDropDown; 
    	}
    public WebElement getPincodeTF() {
    	return pincodeTF; 
    	}
    public WebElement getPhoneNumberTF() {
    	return phoneNumberTF;
    	}
    public WebElement getCashOnDeliveryButton() {
    	return cashOnDeliveryButton; 
    	}
    public WebElement getCompleteOrderButton() { 
    	return completeOrderButton; 
    	}
    public WebElement getPincodeErrorMsg() {
    	return pincodeErrorMsg; 
    	}

    //  Actions
    public void selectState(String stateName) {
        Select select = new Select(stateDropDown);
        select.selectByVisibleText(stateName);
    }

    public void scrollToButton() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", completeOrderButton);
    }

   
    public void enterPincode(String pincode) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='" + pincode + "';", pincodeTF);
        js.executeScript("arguments[0].dispatchEvent(new Event('change'));", pincodeTF);
        js.executeScript("arguments[0].dispatchEvent(new Event('blur'));", pincodeTF);
    }

    public void enterPhoneNumber(String phone) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='" + phone + "';", phoneNumberTF);
        js.executeScript("arguments[0].dispatchEvent(new Event('change'));", phoneNumberTF);
        js.executeScript("arguments[0].dispatchEvent(new Event('blur'));", phoneNumberTF);
    }
    
  
}
