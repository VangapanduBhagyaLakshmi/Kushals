package kushals_Execution;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Keys;
import org.testng.Assert;
//import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClassTest;
import genericUtility.ExcelFileUtility;
import objectRepository.CartPage;
import objectRepository.CheckOutPage;
import objectRepository.HomePage;
//@Listeners(listenersUtility.ListenersImplementation.class)
public class MoveToPaymentTest_5 extends BaseClassTest {

    @Test
    public void MoveToPayementTest() throws EncryptedDocumentException, IOException, InterruptedException {
        
    	
    	
    	
        // Add product to cart 
        HomePage homepage = new HomePage(driver);
        homepage.getBanglesModule().click();
        homepage.getClickBangleProduct().click();
        homepage.getClickOnsize().click();
        homepage.getAddtoBagButton().click();

        CartPage cart = new CartPage(driver);
        cart.getClcikOrderNowButton().click();

        //  Read data from Excel
        ExcelFileUtility eutil = new ExcelFileUtility();

        String Fname   = eutil.toReadDataFromExcelFile("DeliveryAddress", 1, 0);
        String Lname   = eutil.toReadDataFromExcelFile("DeliveryAddress", 1, 1);
        String ADDRESS = eutil.toReadDataFromExcelFile("DeliveryAddress", 1, 2);
        String APART   = eutil.toReadDataFromExcelFile("DeliveryAddress", 1, 3);
        String CITY    = eutil.toReadDataFromExcelFile("DeliveryAddress", 1, 4);
        String STATE   = eutil.toReadDataFromExcelFile("DeliveryAddress", 1, 5);

        //  invalid pincode
        String PINCODE = eutil.toReadDataFromExcelFile("DeliveryAddress", 1, 6);
       // String PHONENUMBER = eutil.toReadDataFromExcelFile("DeliveryAddress", 1, 7);

        //  Fill Checkout Page
        CheckOutPage checkout = new CheckOutPage(driver);

        checkout.getFirstNameTF().sendKeys(Fname);
        checkout.getLastNameTF().sendKeys(Lname);
        checkout.getAddressTF().sendKeys(ADDRESS);
        checkout.getApartmentTF().sendKeys(APART);
        checkout.getCityTF().sendKeys(CITY);
        checkout.selectState(STATE);

        //  Enter wrong pincode & press Enter
        checkout.getPincodeTF().sendKeys(PINCODE, Keys.ENTER);
        Thread.sleep(2000);
        
//        checkout.getPhoneNumberTF().sendKeys(PHONENUMBER,Keys.ENTER);
        

////         Validate error message 
//        WebElement errorMsg = checkout.getPincodeErrorMsg(); 
//        if (errorMsg.isDisplayed()) {
////            System.out.println(" Invalid Pincode Error Displayed: " + errorMsg.getText());
//            Assert.fail("Test Failed: Invalid Pincode was entered and error appeared.");
//           
//        }
        
//        String actual=checkout.getPincodeErrorMsg().getText();
//        String expected="Enter a valid postal code for Karnataka";
//        soft.assertEquals(actual, expected);
//        soft.assertAll();
        
      
        Assert.assertTrue(false,"Enter a valid postal code for Karnataka");

        //  Continue only if no error 
//        checkout.getCashOnDeliveryButton().click();
//        Thread.sleep(2000);
//        checkout.scrollToButton();
//        Thread.sleep(2000); 
    }
}
