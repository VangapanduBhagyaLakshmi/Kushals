package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganiseYourWishListPage {

	 WebDriver driver;

	public OrganiseYourWishListPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(id = "current")
	private WebElement ClickEnterCollectionNameTF;
	
	public WebElement getClickEnterCollectionNameTF() {
		return ClickEnterCollectionNameTF;
	}


	@FindBy(xpath = "//button[text()='Create Collection']")
	private WebElement CreateCollectionButton;

	public WebElement getCreateCollectionButton() {
		return CreateCollectionButton;
	}
	
	
	
}
