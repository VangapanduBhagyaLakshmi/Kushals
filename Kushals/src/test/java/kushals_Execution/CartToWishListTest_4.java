package kushals_Execution;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
//import org.testng.Reporter;
//import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import baseClass.BaseClassTest;
import genericUtility.WebDriverUtility;
import objectRepository.CartPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.WelcomePage;

//@Listeners(listenersUtility.ListenersImplementation.class)


public class CartToWishListTest_4 extends BaseClassTest {
@Test
	public void CartToWishlistTest() throws InterruptedException {
	    
	    SoftAssert soft=new SoftAssert();
	    
	    LoginPage login=new LoginPage(driver);
	    login.getKushalsLogo().click();
	    
		HomePage homepage=new HomePage(driver);
		homepage.getClickSilverModule().click();
		homepage.scrollAndClickDesiCore();
		homepage.getClickKadaLink().click();
		Thread.sleep(2000);
		homepage.getClickProduct().click();
		Thread.sleep(3000);
		homepage.getAddToBagButton().click();
		Thread.sleep(2000);
		
		CartPage cp=new CartPage(driver);
		cp.getClickDeleteIcon().click();
		Thread.sleep(3000);
		cp.getClickMoveToWishListButton().click();
		Thread.sleep(5000);
		

	    WelcomePage wp=new WelcomePage(driver);
		WebElement wishlist = wp.getClickWishlistIcon();
        WebDriverUtility wait= new WebDriverUtility();	
		wait.waitForElementToBeClickable(driver, wishlist);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true);", wishlist);
		
		

		String actual=homepage.getWishlistProduct().getText();
	    String expected="Silver Kada";
	    soft.assertEquals(actual, expected);
	    soft.assertAll();
		 
		  
//		 WebElement loginIcon = wp.getLoginIcon();
//		 jse.executeScript("arguments[0].scrollIntoView(true);", loginIcon);
//		 loginIcon.click();
//		  click logout button
//		  login.getLogoutButton().click();
//		  Thread.sleep(2000);
//		  Reporter.log("Successfully logout",true);
	    
	}
}
