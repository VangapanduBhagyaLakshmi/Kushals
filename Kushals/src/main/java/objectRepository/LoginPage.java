
package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class LoginPage {

	 WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	//For login credentials
	@FindBy(id = "customer_email")
	private WebElement LoginEmail;
	
	@FindBy(id = "customer_password")
	private WebElement LoginPwd;
	
	@FindBy(xpath="//button[text()='Sign In']")
	private WebElement SignUpButton;
    
	//getters
	public WebElement getLoginEmail() {
		return LoginEmail;
	}

	public WebElement getLoginPwd() {
		return LoginPwd;
	}

	public WebElement getSignUpButton() {
		return SignUpButton;
	}
	
	
	@FindBy(xpath = "//input[@class='ct_mobile ct_otp ct_active ct_type']")
	private WebElement loginPhoneTF;
	public WebElement getLoginPhoneTF() {
		return loginPhoneTF;
	}

	@FindBy(xpath = "//label[text()='Enter Mobile Number']")
	private WebElement phoneNumbeRTF;
	public WebElement getPhoneNumbeRTF() {
		return phoneNumbeRTF;
	}

	@FindBy(xpath="//button[text()='Get OTP']")
	private WebElement clickOtpButton;
	public WebElement getClickOtpButton() {
		return clickOtpButton;
	}
    
	@FindBy(xpath = "//button[text()='Login']")
	private WebElement clickLoginButton;
	public WebElement getClickLoginButton() {
		return clickLoginButton;
	}

	//Click main logo for home page
	@FindBy(xpath = "//a[@title=\"Kushal's Retail Pvt Ltd.\"]//img")
	private WebElement KushalsLogo;
	public WebElement getKushalsLogo() {
		return KushalsLogo;
	}
    
	public void LoginToApplication(String email,String password) {
		WebDriverUtility wdu= new WebDriverUtility();
		wdu.Maximizeandtime(driver);
//		getLoginEmail().click();
//		getLoginEmail().sendKeys(email);
//		getLoginPwd().click();
//		getLoginPwd().sendKeys(password);
//		getSignUpButton().click();
	}


	//for adding address for profile update
	@FindBy(xpath = "//span[contains(text(),'hassle-free checkout')]")
    private WebElement ClickOnAddress;

    @FindBy(xpath = "//span[text()='Add New Address']")
    private WebElement ClickAddNewAddress;

    @FindBy(xpath = "//div[contains(@class,'_pincode_box')]//input")
    private WebElement PincodeInput;

    @FindBy(name = "address[address2]")
    private WebElement ClickHouseNoTF;

    @FindBy(id = "address_address2_new")
    private WebElement ClickStreetTF;

    @FindBy(id = "address_first_name_new")
    private WebElement NameTF;

    @FindBy(id = "address_phone_new")
    private WebElement PhoneTF;

    @FindBy(xpath = "(//button[text()='Save'])[1]")
    private WebElement ClickSaveBuuton;
    
//    @FindBy(partialLinkText="Cancel")
//    private WebElement ClickCancelButton;
//    public WebElement getClickCancelButton() {
//		return ClickCancelButton;
//	}

	// === Getters ===
    public WebElement getClickOnAddress() {
        return ClickOnAddress;
    }

    public WebElement getClickAddNewAddress() {
        return ClickAddNewAddress;
    }

    public WebElement getPincodeInput() {
        return PincodeInput;
    }

    public WebElement getClickHouseNoTF() {
        return ClickHouseNoTF;
    }

    public WebElement getClickStreetTF() {
        return ClickStreetTF;
    }

    public WebElement getNameTF() {
        return NameTF;
    }

    public WebElement getPhoneTF() {
        return PhoneTF;
    }

    public WebElement getClickSaveBuuton() {
        return ClickSaveBuuton;
    }
	//click on logout
    
    @FindBy(xpath = "//a[text()='Log out']" )
    private WebElement LogoutButton;

	public WebElement getLogoutButton() {
		return LogoutButton;
	}
    
	//click on earring product
	@FindBy(xpath="//div[text()='Zircon Earring']")
	private WebElement ProdInwishlist;

	public WebElement getProdInwishlist() {
		return ProdInwishlist;
	}
	
	
//	@FindBy(xpath="//div[contains(text(),'Zircon Necklace')]")
//	private WebElement zirconNecklacePage;
//
//	public WebElement getZirconNecklacePage() {
//		return zirconNecklacePage;
//	}
	
	
	
	
	
	
	
	
}
