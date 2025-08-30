package kushals_Execution;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.sikuli.script.FindFailed;
import org.testng.Reporter;
//import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import baseClass.BaseClassTest;
import genericUtility.ExcelFileUtility;
import objectRepository.AddGiftingOptionsPage;
import objectRepository.CartPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.WelcomePage;
//@Listeners(listenersUtility.ListenersImplementation.class)
public class AddToCartTest_3 extends BaseClassTest{

	
	@Test
	public void AddtoCartandGiftTest() throws InterruptedException, EncryptedDocumentException, IOException, FindFailed {
		
		SoftAssert soft=new SoftAssert();
		LoginPage login=new LoginPage(driver);
		login.getKushalsLogo().click();
		
		HomePage homepage=new HomePage(driver);
		homepage.getClickEarringsModule().click();
		
		homepage.getClickFirstEarring().click();
		homepage.getAddToBagButton().click();
		
		
		CartPage cp=new CartPage(driver);
		Thread.sleep(3000);
		cp.getClickGiftingOptionLink().click();
		
		AddGiftingOptionsPage agp=new AddGiftingOptionsPage(driver);
		agp.getAddMessageLink().click();
		
		agp.getClickNoteButton().click();
   
	    ExcelFileUtility eutil= new ExcelFileUtility();
	    String textdata = eutil.toReadDataFromExcelFile("Note", 1, 1);
	    WebElement textarea = agp.getClickTextArea();
	    textarea.click();
	    textarea.sendKeys(textdata);
	    Thread.sleep(3000);
	    agp.getSaveButton().click();
	    Thread.sleep(3000);
	    
	    //Assertion
	    String expected="Your gift is ready!";
	    String actual=cp.getGiftsuccessmessage().getText();
	    soft.assertEquals(actual, expected);
	    soft.assertAll();
	    
	    
	    cp.getClickCrossButton().click();
	    Thread.sleep(2000);
	    
	  //click login icon
		  WelcomePage wp=new WelcomePage(driver);
		  wp.getLoginIcon().click();
//      // click logout button
		  login.getLogoutButton().click();
		  Thread.sleep(2000);
		  Reporter.log("Successfully logout",true);
	   
	}
	
}
