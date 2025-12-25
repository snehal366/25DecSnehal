package com.SauceDemo.TestClass;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.SauceDemo.POMClass.HomePOMClass;
import com.SauceDemo.POMClass.LoginPOMClass;
import com.SauceDemo.UtilityClass.ScreenshotClass;
import org.testng.Assert;


public class TC03_VerifyBagProductFunctionality extends TestBaseClass
{

		
		@Test
		public void verifyBagProductFunctionality() throws IOException
		{
			
			//--homePage--//
			
			//bag product
			HomePOMClass hp = new HomePOMClass(driver);
			hp.clickBagButton();
			log.info("Bag product will get selected");
			
			ScreenshotClass.takeScreenshot(driver);
			//--validation--//
			String expectedProduct = "1";
			
			String actualProduct = hp.getTextFromAddToCart();
			log.info("actual product->"+actualProduct);
			
			log.info("apply validation");
			
			Assert.assertEquals(actualProduct, expectedProduct);

			
			}
		
		

	
}
