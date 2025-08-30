package baseClass;


import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;

import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;
import objectRepository.WelcomePage;
import objectRepository.LoginPage;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseClassTest {
	public WebDriver driver;
	public static WebDriver sDriver;
	PropertyFileUtility pop=new PropertyFileUtility();

  @BeforeMethod
  public void beforeMethod() throws IOException, InterruptedException {
	  
	  
	  LoginPage lp= new LoginPage(driver);
	  String link=pop.getDataFromPropertyFile("url");
	  String UN=pop.getDataFromPropertyFile("email");
	  String Pwd=pop.getDataFromPropertyFile("password");
	  String mobileNo=pop.getDataFromPropertyFile("phoneNumber");
	  driver.get(link);
	  
	  WelcomePage wp=new WelcomePage(driver);
	  wp.getNotifcationButton().click();
	  wp.getLoginIcon().click();
	  
	  sDriver= driver;
	  try {
	 
//	  sDriver= driver;
		  if(lp.getLoginEmail().isDisplayed()) {
			  lp.getLoginEmail().click();
			  lp.getLoginEmail().sendKeys(UN);
			  lp.getLoginPwd().click();
			  lp.getLoginPwd().sendKeys(Pwd);
			  lp.getSignUpButton().click();
			  Reporter.log("Successfully login",true);
		  }
	  } catch (Exception e) { 
		  lp.getPhoneTF().click();
		  lp.getPhoneNumbeRTF().sendKeys(mobileNo);
		  lp.getClickOtpButton().click();
		  Thread.sleep(10000);
		  lp.getClickLoginButton().click();
		  Thread.sleep(5000);
		  
	  }
	  
  }

  @AfterMethod
  public void afterMethod() throws InterruptedException {

  }

  @BeforeClass
  public void beforeClass() throws IOException {
	  
	  WebDriverUtility wdu=new WebDriverUtility();
	  String browser = pop.getDataFromPropertyFile("browser");
	  driver=wdu.LaunchBrowser(browser);
	  wdu.Maximizeandtime(driver);
	  Reporter.log("browser is launched",true);
	  
  }

  @AfterClass
  public void afterClass() throws InterruptedException {
	  Reporter.log("Closing the borowser",true);
	  Thread.sleep(2000);
	  driver.quit();
  }

  @BeforeTest
  public void beforeTest() {
	  Reporter.log("====pre-Conditions====",true);
  }

  @AfterTest
  public void afterTest() {
	  Reporter.log("====Post-Conditions====",true);
  }

  @BeforeSuite
  public void beforeSuite() {
	  Reporter.log("====Database connectivity is successfull====",true);
  }

  @AfterSuite
  public void afterSuite() {
	  Reporter.log("====Database connectivity disconnected=====",true);
  }

}
