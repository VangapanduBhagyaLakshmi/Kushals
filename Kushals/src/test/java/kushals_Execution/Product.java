package kushals_Execution;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

import baseClass.BaseClassTest;
import genericUtility.WebDriverUtility;

import objectRepository.CartPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.WelcomePage;

public class Product extends BaseClassTest{

	@Test
	public void CartToWishlist() throws InterruptedException {
		
		
		LoginPage login=new LoginPage(driver);
		login.getKushalsLogo().click();
		
		HomePage home=new HomePage(driver);
		home.hoverAndClickMaangTikka();
		
		
		home.getClickFirstMaangTikka().click();
		home.getAddtoBagButton().click();
		
		CartPage cart=new CartPage(driver);
		cart.getClickDeleteIcon().click();
		
		cart.getClickMoveToWishListButton().click();
		
//		cart.getClickCrossButton().click();
		
		
//		login.getKushalsLogo().click();
		
		

		Thread.sleep(2000);
	WelcomePage wp=new WelcomePage(driver);
//	wp.getLoginIcon().click();
	
	
		WebElement wishlist = wp.getClickWishlistIcon();

        WebDriverUtility wait= new WebDriverUtility();
		
		wait.waitForElementToBeClickable(driver, wishlist);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true);", wishlist);
//		wishlist.click();
		
		//click login icon
//		  WelcomePage wp=new WelcomePage(driver);
		  wp.getLoginIcon().click();
    // click logout button
//		  LoginPage login=new LoginPage(driver);
		  login.getLogoutButton().click();
		  Thread.sleep(2000);
		  Reporter.log("Successfully logout",true);
		
	}
	
}
