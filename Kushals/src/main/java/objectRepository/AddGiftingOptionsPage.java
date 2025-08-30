package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddGiftingOptionsPage {

	 WebDriver driver;

	public AddGiftingOptionsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath="//span[text()='Add a Message']")
	private WebElement AddMessageLink;

	public WebElement getAddMessageLink() {
		return AddMessageLink;
	}
	
//	@FindBy(xpath="//input[@type='file' and contains(@accept,'video')]")
//    private WebElement giftVideoUpload;
//
//    public WebElement getGiftVideoUpload() {
//        return giftVideoUpload;
//    }
//
//    // Method to upload video
//    public void uploadGiftVideo(String filePath) {
//        giftVideoUpload.sendKeys(filePath);
//    }
	
	
	@FindBy(xpath = "//div[@class='ct_record ct_video_upload']")
	private WebElement clickUploadVideo;

	public WebElement getClickUploadVideo() {
		return clickUploadVideo;
	}

	@FindBy(xpath = "//span[text()='Note']")
	private WebElement ClickNoteButton;

	public WebElement getClickNoteButton() {
		return ClickNoteButton;
	}
	
	@FindBy(xpath = "//textarea[@id='ct_gif_msg']")
	private WebElement ClickTextArea;

	public WebElement getClickTextArea() {
		return ClickTextArea;
	}
	
	
	@FindBy(xpath = "//button[text()='Save']")
	private WebElement SaveButton;

	public WebElement getSaveButton() {
		return SaveButton;
	}


	public void setSaveButton(WebElement saveButton) {
		SaveButton = saveButton;
	}
	
	
	
	
	
	
}
