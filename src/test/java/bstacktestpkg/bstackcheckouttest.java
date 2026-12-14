package bstacktestpkg;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import bstackbasepkg.bstackbase;
import bstackbasepkg.bstackreport;
import bstackpagepkg.bstackcheckout;
import bstackpagepkg.bstackhomepage;
import bstackpagepkg.bstackloginpage;
import bstackpagepkg.bstackproduct;

public class bstackcheckouttest extends bstackbase {
	bstackhomepage home;
	bstackloginpage log;
	bstackproduct prod;
	bstackcheckout check;
	
	
	public void gotocheckout() throws InterruptedException {

	    bstackproduct prod = new bstackproduct(driver);
	    prod.addonecart();
//	    prod.cartcount.click();
	    Thread.sleep(5000);
	    prod.checkoutbuttonvalidation();
	}
	
//	@Test(priority=1)
//	public void logoverification() throws IOException,InterruptedException
//	{
//		driver.get(url);
//		home=new bstackhomepage(driver);
//		home.signinclick();
//		log=new bstackloginpage(driver);
//		log.loginverify();
//	    test=extent.createTest("Checkout Page Logo Validation");
//		prod = new bstackproduct(driver);
//		prod.additemstocart();
//		prod.cartcount.click();
//		prod.checkoutbuttonvalidation();
//		check=new bstackcheckout(driver);
//		WebElement logos=check.logoverify();
//		if(logos.isDisplayed())
//		{
//			System.out.println("Checkout Page Logo is displayed");
//			test.pass("Checkout Page Logo displayed");
//		}
//		else
//		{
//			String screenshotname="Checkout Page Logo validation";
//			bstackreport.screenshotMethod(driver, screenshotname);
//			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
//			test.fail("Checkout Page Logo not displayed");
//			Assert.fail("");
//		}	
//
//	}
	
	@Test(priority=1)
	public void checkoutwithnullvalue() throws IOException,InterruptedException
	{
//	     driver.get(url);
//		
//		home=new bstackhomepage(driver);
//		home.signinclick();
//		log=new bstackloginpage(driver);
//		log.loginverify();
		test=extent.createTest("Checkout With Null Validation");
		prod = new bstackproduct(driver);
		check = new bstackcheckout(driver);
		Thread.sleep(5000);
		prod.additemstocart();
		Thread.sleep(5000);
		prod.cartcount.click();
		prod.checkoutbuttonvalidation();
		Thread.sleep(5000);
		check.nullvalueverify();
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/confirmation";
		if(actual.equals(expected))
		{
			test.pass("checkout with null data is passed");
		}
		else
		{
			String screenshotname="Checkout with null Button";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("checkout with null data is failed");
			Assert.assertEquals(actual,expected);
		}
					
	}
//	
	@Test(priority=3)
	public void numbersinfirstname() throws IOException,InterruptedException
	{
//		driver.get("https://bstackdemo.com/checkout");
		test=extent.createTest(" Numeric In FirstName");
		check = new bstackcheckout(driver);
		check.firstname("12345");
		check.lastname("jinu");
		check.addressverify("abc123,hdcg");
		check.stateverify("kerala");
		check.postalverify("657743");
		check.buttonverify();
		Thread.sleep(5000);
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/checkout";
		System.out.print(actual+"and"+expected);
		if(actual.equals(expected))
		{
			
			test.pass("FirstName validation successful");
		}
		else
		{
			String screenshotname="FirstName Validation";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("FirstName accepts numbers");
			Assert.fail("FirstName accepts numbers");
		}
	}
//	
	@Test(priority=4)
	public void numbersinlastname() throws IOException,InterruptedException
	{
		driver.get("https://bstackdemo.com/?signin=true");
		test=extent.createTest(" Numeric in lastName");
		gotocheckout();
		check = new bstackcheckout(driver);
		check.firstname("JINU");
		check.lastname("1234");
		check.addressverify("abc123,hdcg");
		check.stateverify("kerala");
		check.postalverify("657743");
		check.buttonverify();
		Thread.sleep(5000);
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/checkout";
		if(actual.equals(expected))
		{
			test.pass("LastName validation successful");
		}
		else
		{
			String screenshotname="LastName Validation";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("LastName accepts numbers");
			Assert.fail("LastName accepts numbers");
		}
	}
	
	@Test(priority=5)
	public void specialcharinfname() throws IOException,InterruptedException
	{
		driver.get("https://bstackdemo.com/?signin=true");
		test=extent.createTest(" special character in firstname");
		gotocheckout();
		check = new bstackcheckout(driver);
		check.firstname("JINU@#");
		check.lastname("sam");
		check.addressverify("abc123,hdcg");
		check.stateverify("kerala");
		check.postalverify("657743");
		check.buttonverify();
		Thread.sleep(5000);
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/checkout";
		if(actual.equals(expected))
		{
			test.pass("Special character in firstname successful");
		}
		else
		{
			String screenshotname="Special character in firstname";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("FirstName accepts special characters");
			Assert.fail("FirstName accepts special characters");
		}
	}
	
	@Test(priority=6)
	public void specialcharinlastname() throws IOException,InterruptedException
	{
		driver.get("https://bstackdemo.com/?signin=true");
		test=extent.createTest(" special character in lastname");
		gotocheckout();
		check = new bstackcheckout(driver);
		check.firstname("JINU");
		check.lastname("sam@#");
		check.addressverify("abc123,hdcg");
		check.stateverify("kerala");
		check.postalverify("657743");
		check.buttonverify();
		Thread.sleep(5000);
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/checkout";
		if(actual.equals(expected))
		{
			test.pass("Special character in lastname successful");
		}
		else
		{
			String screenshotname="Special character in lastname";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("LastName accepts special characters");
			Assert.fail("LastName accepts special characters");
		}
	}
	
	@Test(priority=7)
	public void specialcharinaddress() throws IOException,InterruptedException
	{
		driver.get("https://bstackdemo.com/?signin=true");
		test=extent.createTest(" special character in address");
		gotocheckout();
		check = new bstackcheckout(driver);
		check.firstname("JINU");
		check.lastname("sam");
		check.addressverify("abc123#$@");
		check.stateverify("kerala");
		check.postalverify("657743");
		check.buttonverify();
		Thread.sleep(5000);
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/checkout";
		if(actual.equals(expected))
		{
			test.pass("Special character in address successfull ");
		}
		else
		{
			String screenshotname="Special character in address";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("Address accepts special characters");
			Assert.fail("Address accepts special characters");
		}
	}
	
	@Test(priority=8)
	public void numbersinstate() throws IOException,InterruptedException
	{
		driver.get("https://bstackdemo.com/?signin=true");
		test=extent.createTest(" Numeric in state");
		gotocheckout();
		check = new bstackcheckout(driver);
		check.firstname("JINU");
		check.lastname("1234");
		check.addressverify("abc123,hdcg");
		check.stateverify("123456");
		check.postalverify("657743");
		check.buttonverify();
		Thread.sleep(5000);
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/checkout";
		if(actual.equals(expected))
		{
			test.pass("state validation successful");
		}
		else
		{
			String screenshotname="state Validation";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("State accepts numbers");
			Assert.fail("State accepts numbers");
		}
	}
	
	@Test(priority=9)
	public void alphabetsinpostal() throws IOException,InterruptedException
	{
		driver.get("https://bstackdemo.com/?signin=true");
		test=extent.createTest(" Alphabet in postal");
        gotocheckout();
		check = new bstackcheckout(driver);
		check.firstname("JINU");
		check.lastname("sam");
		check.addressverify("abc123,hdcg");
		check.stateverify("kerala");
		check.postalverify("hgsfdhg");
		check.buttonverify();
		Thread.sleep(5000);
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/checkout";
		if(actual.equals(expected))
		{
			test.pass("Alphabets in postal validation successful");
		}
		else
		{
			String screenshotname="Alphabets in postal";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("FirstName accepts special characters");
			Assert.fail("FirstName accepts special characters");
		}
	}

	
	
	
	@Test(priority=10)
	public void whitespaceinwebelements() throws IOException,InterruptedException
	{
		driver.get("https://bstackdemo.com/?signin=true");
		test=extent.createTest(" whitespace in webelements");
		gotocheckout();
		check = new bstackcheckout(driver);
		check.firstname(" ");
		check.lastname(" ");
		check.addressverify(" ");
		check.stateverify(" ");
		check.postalverify(" ");
		check.buttonverify();
		Thread.sleep(5000);
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/checkout";
		if(actual.equals(expected))
		{
			test.pass("whitespace in webelements successful");
		}
		else
		{
			String screenshotname="whitespace in webelements";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("webelements accepts whitespaces");
			Assert.fail("webelements accepts whitespaces");
		}
	}

	
	@Test(priority=11)
	public void enterkeyvalidation() throws IOException,InterruptedException
	{
		driver.get("https://bstackdemo.com/?signin=true");
		test=extent.createTest(" enter key pressing");
		gotocheckout();
		check = new bstackcheckout(driver);
		check.firstname("jinu");
		check.lastname("sam");
		check.addressverify("abc123,asd");
		check.stateverify("kerala");
		check.postalverify("654732");
		check.enterkeypress();
		Thread.sleep(5000);
		String actual= driver.getCurrentUrl();
		String expected="https://bstackdemo.com/confirmation";
		if(actual.equals(expected))
		{
			test.pass("enterkey pressing is successful");
		}
		else
		{
			String screenshotname="enterkey pressing";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("enterkey pressing is failed");
			Assert.fail("enterkey pressing is failed");
		}
	}
	
	
	

}
