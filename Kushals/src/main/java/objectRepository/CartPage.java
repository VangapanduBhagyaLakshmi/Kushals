package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class CartPage {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	@FindBy(xpath="//h2[text()='Gifting Options']")
	private WebElement ClickGiftingOptionLink;

	public WebElement getClickGiftingOptionLink() {
		return ClickGiftingOptionLink;
	}
	
	
	
	@FindBy(xpath = "//img[contains(@class,'cart_remove_btn ')]")
	private WebElement ClickDeleteIcon;

	public WebElement getClickDeleteIcon() {
		return ClickDeleteIcon;
	}
	
	@FindBy(xpath = "//button[text()='Move To Wishlist']")
	private WebElement ClickMoveToWishListButton;

	public WebElement getClickMoveToWishListButton() {
		return ClickMoveToWishListButton;
	}
	
	
	@FindBy(xpath="(//*[name()='svg'][@class='feather feather-x'])[14]")
	private WebElement ClickCrossButton;
	
	public WebElement getClickCrossButton() {
		return ClickCrossButton;
	}

	
	
	
	//add prod to cart and move to payment
	
	

	@FindBy(xpath = "//button[text()='Order Now']")
	private WebElement ClcikOrderNowButton;

	public WebElement getClcikOrderNowButton() {
		return ClcikOrderNowButton;
	}
	
	
	
	
	@FindBy(xpath="//span[text()='Your gift is ready!']")
	private WebElement giftsuccessmessage;

	public WebElement getGiftsuccessmessage() {
		return giftsuccessmessage;
	}
	
	
	
	@FindBy(xpath = "//input[@data-line='1']")
	private WebElement quantityOfProduct;

	public WebElement getQuantityOfProduct() {
		return quantityOfProduct;
	}
	
	@FindBy(xpath = "(//*[name()='line'])[28]")
	private WebElement crossButton;

	public WebElement getCrossButton() {
		return crossButton;
	}
	
	@FindBy(xpath = "//button[text()='Remove']")
	private WebElement removeButton;

	public WebElement getRemoveButton() {
		return removeButton;
	}
	
	
	
	
}
