package bstacktestpkg;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import bstackbasepkg.bstackbase;
import bstackbasepkg.bstackreport;
import bstackpagepkg.bstackhomepage;




public class bstackhometest extends bstackbase
{
	
	bstackhomepage home;
	
	@Test(priority=1)
	public void logoverify() throws IOException
	{
		driver.get("https://bstackdemo.com/");
		test = extent.createTest("Logo verification");
		home=new bstackhomepage(driver);
		WebElement logos = home.logoverification();
		if(logos.isDisplayed())
		{
			test.pass("Logo displayed");
		}
		else
		{
			String screenshotName="logo_validation";
			bstackreport.screenshotMethod(driver, screenshotName);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotName + ".png");
			test.fail("Logo not displayed ");
			Assert.fail("Logo not displayed");
		}
	}
	
	@Test(priority=2)
	public void titleverification()throws IOException
	{
		driver.get("https://bstackdemo.com/");
		  test = extent.createTest("Title Validation");
		  
		  String actual= driver.getTitle();
		  String expected= "Stackdemo";
		  if (expected.equals(actual)) {
			  test.pass("Title validation passed");
		  } else {
			  String screenshotName="title_validation";
				bstackreport.screenshotMethod(driver, screenshotName);
				test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotName + ".png");
				test.fail("Title validation failed ");
				Assert.fail("Title validation failed");
			}
	}
	
	@Test(priority=3)
	public void signinverify()throws IOException
	{
		test=extent.createTest("signin validation");
		 home.signinclick();

		    WebDriverWait wait = new WebDriverWait(
		        driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.urlContains("signin"));

		    String actualUrl = driver.getCurrentUrl();

		    if(actualUrl.equals(" https://bstackdemo.com/signin")) {
				test.pass("signin button clicked successfully");
			}
			
			else {
				String screenshotName ="signin button failed";
				bstackreport.screenshotMethod(driver, screenshotName);
				test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse-workspace\\SwagLabmaven\\Reports\\" + screenshotName + ".png");
				test.fail("signin button failed");
				Assert.fail("signin button test failed");
			}
	}
	

}
