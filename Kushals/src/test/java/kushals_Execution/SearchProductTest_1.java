package kushals_Execution;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
//import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import baseClass.BaseClassTest;
import genericUtility.ExcelFileUtility;
import objectRepository.CartPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.WelcomePage;

//@Listeners(listenersUtility.ListenersImplementation.class)

public class SearchProductTest_1 extends BaseClassTest {

	 ExcelFileUtility eutil= new ExcelFileUtility();
	 @Test
	  public void LoginandSearchProductTest() throws EncryptedDocumentException, IOException, InterruptedException {
		  
		 SoftAssert soft=new SoftAssert();
		 //Click main logo
		 LoginPage login=new LoginPage(driver);
		 login.getKushalsLogo().click();
		 
		 //fetching data from excel file to enter keyword in saerchbar 
		 String searchdata = eutil.toReadDataFromExcelFile("Searchdata", 1, 1);
		 HomePage hp=new HomePage(driver);
		 WebElement searchbar=hp.getSearchBar();
		 searchbar.click();
		 searchbar.sendKeys(searchdata);
		 searchbar.submit();
		
		 //click zirconnecklace from catageroies
		 hp.getZirconNecklaceLink().click();
		 
		 //click ZirconNrcklace product
		 hp.getNecklaceProduct().click();
		 
		 //click quantity
		 hp.getIncreaseProduct().click();
		 
		 //click addtobag
		 hp.getAddtoBagButton().click();
		 
		 //Assertion
		 CartPage cart=new CartPage(driver);
		 String actual=cart.getQuantityOfProduct().getAttribute("value");
		 String expect="2";
		 //Click cross
		 cart.getCrossButton().click();
		 soft.assertEquals(actual, expect);
		 soft.assertAll();
		 
//		 //click login icon
		  WelcomePage wp=new WelcomePage(driver);
		  wp.getLoginIcon().click();
        // click logout button
		  login.getLogoutButton().click();
		  Thread.sleep(2000);
		  Reporter.log("Successfully logout",true);
		 
		 
		
	   
	 
	 }
	 
}