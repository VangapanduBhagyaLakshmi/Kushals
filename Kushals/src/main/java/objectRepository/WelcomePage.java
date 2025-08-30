package objectRepository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class WelcomePage {

	WebDriver driver;

	public WelcomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	//To handle popup
	@FindBy(id = "secondaryButton")
	private WebElement NotifcationButton;
	
	public WebElement getNotifcationButton() {
		return NotifcationButton;
	}

	//To click LoginIcon
	@FindBy(xpath="//*[name()='path' and contains(@d,'M15.6743 2')]")
	private WebElement LoginIcon;

	public WebElement getLoginIcon() {
		return LoginIcon;
	}
	
	//To logout
//	
//	@FindBy(xpath="//a[text()='Log out']")
//	private WebElement LogoutButton;
//
//	public WebElement getLogoutButton() {
//		return LogoutButton;
//	}
//	
	
	@FindBy(xpath="//img[@class='cart-link__icon']")
	private WebElement clickWishlistIcon;

	public WebElement getClickWishlistIcon() {
		return clickWishlistIcon;
	}
	
	
	
}

