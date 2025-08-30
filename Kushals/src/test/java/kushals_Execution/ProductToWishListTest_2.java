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
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.OrganiseYourWishListPage;
import objectRepository.WelcomePage;

//@Listeners(listenersUtility.ListenersImplementation.class)

public class ProductToWishListTest_2 extends BaseClassTest{

	
	 //AddproductToWishlist
	 @Test
	 public void selectAntiqueFromBanglesTest() throws InterruptedException, EncryptedDocumentException, IOException {
		 
		 
		    SoftAssert soft=new SoftAssert();
	        //hover bangles and click antique
		    ExcelFileUtility eutil=new ExcelFileUtility();
		    HomePage homePage = new HomePage(driver);
	        homePage.hoverAndClickAntique();
	        Thread.sleep(3000);
	        
	       //Click first Antique bangle
	        homePage.getFirstAntiqueBangle().click();
		    
		    //click on wishlisticon
	        homePage.getWishlistIcon().click();
	        
		    
		    //Enter collection name and Create
		    String CollectionName = eutil.toReadDataFromExcelFile("WishList", 1, 1);
		    OrganiseYourWishListPage wishlistpage=new OrganiseYourWishListPage(driver);
		    WebElement CollectionNameTF = wishlistpage.getClickEnterCollectionNameTF();
		    CollectionNameTF.click();
		    CollectionNameTF.sendKeys(CollectionName);
		    
		    //clicking createcollectionbutton
		    wishlistpage.getCreateCollectionButton().click();
		    Thread.sleep(3000);
		    
		    
		    //clicking main wishlisticon
		    homePage.getMainWishListIcon().click();
		    Thread.sleep(5000);
		    
		  //Assertion(Validation for product visilble in wishlist or not)
		    String actual=homePage.getProductinWishlist().getText();
		    String expected="FestiveCollection";
		    soft.assertEquals(actual, expected);
		    soft.assertAll();
		    
            homePage.getClickThreeDots().click();
             homePage.getClickDeleteicon().click();		    
             homePage.getClickDeleteButton().click();
		    
		    
		    
		  //click login icon
			  WelcomePage wp=new WelcomePage(driver);
			  wp.getLoginIcon().click();
          // click logout button
			  LoginPage login=new LoginPage(driver);
			  login.getLogoutButton().click();
			  Thread.sleep(2000);
			  Reporter.log("Successfully logout",true);
			 
}
}

