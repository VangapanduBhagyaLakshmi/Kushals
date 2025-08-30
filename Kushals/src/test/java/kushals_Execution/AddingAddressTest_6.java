package kushals_Execution;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//import org.testng.asserts.SoftAssert;

import baseClass.BaseClassTest;
import genericUtility.ExcelFileUtility;
import objectRepository.LoginPage;

@Listeners(listenersUtility.ListenersImplementation.class)
public class AddingAddressTest_6 extends BaseClassTest {

    @Test
    public void AddingAddressWithoutHouseNoTest() throws EncryptedDocumentException, IOException, InterruptedException {

//    	SoftAssert soft=new SoftAssert();
    	
        LoginPage login = new LoginPage(driver);
        login.getClickOnAddress().click();
        login.getClickAddNewAddress().click();

        ExcelFileUtility eutil = new ExcelFileUtility();
        String pincode = eutil.toReadDataFromExcelFile("PINCODE", 1, 1);

        // Enter Pincode
        WebElement input = login.getPincodeInput();
        input.click();
        input.sendKeys(String.valueOf(pincode));

        // Wait for address fields to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("address[address2]")));

        // Keep HOUSE NO empty purposely
        WebElement HOUSE = login.getClickHouseNoTF();
        HOUSE.clear();

        // Enter other details
        String Street = eutil.toReadDataFromExcelFile("UpdateAddress", 1, 1);
        String name = eutil.toReadDataFromExcelFile("UpdateAddress", 1, 2);
        String phone = eutil.toReadDataFromExcelFile("UpdateAddress", 1, 3);

        login.getClickStreetTF().sendKeys(Street);
        login.getNameTF().sendKeys(name);
        login.getPhoneTF().sendKeys(phone);

        // Click Save button
        login.getClickSaveBuuton().click();
        
        Assert.assertTrue(false,"please fill out this field....");
        Thread.sleep(3000);
        
        //Click Cancel button
//        login.getClickCancelButton().click();

//        // === Validation Message Assertion ===
//        String actualValidationMessage = HOUSE.getAttribute("validationMessage");
//        String expectedValidationMessage = "Please fill out this field.";
//
//        soft.assertEquals(actualValidationMessage, expectedValidationMessage);
//        soft.assertAll();
    }
}
