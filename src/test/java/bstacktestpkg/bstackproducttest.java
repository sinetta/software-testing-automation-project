package bstacktestpkg;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import bstackbasepkg.bstackbase;
import bstackbasepkg.bstackreport;
import bstackpagepkg.bstackproduct;
import bstackpagepkg.bstackhomepage;
import bstackpagepkg.bstackloginpage;


public class bstackproducttest extends bstackbase{
	bstackhomepage home;
	bstackloginpage log;
	bstackproduct prod;
	
	
	@Test(priority=1)
	public void logoverification() throws IOException,InterruptedException
	{
		driver.get(url);
		log=new bstackloginpage(driver);
		home=new bstackhomepage(driver);
		home.signinclick();
		log.loginverify();
		test=extent.createTest("Product Page Logo Validation");
		prod=new bstackproduct(driver);
		WebElement logos=prod.logoverification();
		if(logos.isDisplayed())
		{
			System.out.println("Product Page Logo displayed");
			test.pass("Product Page Logo displayed");
		}
		else
		{
			String screenshotname="Product Page Logo validation";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("Product Page Logo not displayed");
			Assert.fail("");
		}	

	}
		
	@Test(priority=2)
	public void dropdownverification() throws IOException,InterruptedException
	{
		test=extent.createTest("DropDown Validation");
		prod=new bstackproduct(driver);
		prod.dropdownverification();
		String s=prod.drop.getAttribute("value");
		System.out.println("Selected dropdown value: " + s);
		if(s != null && s.equals("highestprice"))
		{
			test.pass("Dropdown verified");
		}
		else
		{
			String screenshotname="Dropdown Handle";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("Dropdown not verified");
			Assert.fail("Dropdown verification failed");
		}
	}
	
	@Test(priority=3)
	public void getproductdetails() throws IOException,InterruptedException
	{
		test=extent.createTest("Product Details Validation");
		prod=new bstackproduct(driver);
		
		List<WebElement> title = prod.producttitle();
		List<WebElement> price = prod.productprice();
		
		System.out.println("Total no of products:" +title.size());
		
		for(int i=0;i<title.size();i++)
		{
			System.out.println("Product-"+(i+1));
			System.out.println("Title- "+title.get(i).getText());
			System.out.println("Price- "+price.get(i).getText());
			System.out.println("-------------");
		}
		if(title.size()==25  && price.size()==25)
		{
			test.pass("All products fetched successfully");
		}
		else
		{
			String screenshotname="Product Details";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("Failed in fetching product details");
			Assert.fail("");
		}
	}
	
	
	@Test(priority=4)
			public void continueshopbutton() throws IOException,InterruptedException
			{
				test=extent.createTest("Continue Shopping button Validation");
				prod = new bstackproduct(driver);
				prod.cartcount.click();
				prod.continueshopping();
				String actual= driver.getCurrentUrl();
				String expected="https://bstackdemo.com/?signin=true";
				if(actual.equals(expected))
				{
					test.pass("Continue Shopping button verified");
				}
				else
				{
					String screenshotname="Continue Shopping Button";
					bstackreport.screenshotMethod(driver, screenshotname);
					test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss" + screenshotname + ".png");
					test.fail("Continue Shopping button verification failed");
					Assert.assertEquals(actual,expected);
				}
			}
	
	@Test(priority=5)
	public void addtocart() throws IOException, InterruptedException
	{

		test=extent.createTest("Add To Cart Validation");
		prod=new bstackproduct(driver);

		prod.additemstocart();
		String count=prod.getcartcount();
		if(count.equals("25"))
		{
			test.pass("Items added to cart successfully");
			System.out.println("The no of items added to cart: "+count);
		}
		else
		{
			String screenshotname="Add To Cart";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("Add to cart failed ");
			Assert.fail("");
		}
	}
	
	@Test(priority=6)
	public void checkoutclick() throws IOException, InterruptedException
	{
		
		test=extent.createTest("checkout button validation");
		prod = new bstackproduct(driver);
		prod.cartcount.click();
		prod.checkoutbuttonvalidation();
		Thread.sleep(2000);
		String actual= driver.getCurrentUrl();
		if(actual.equals("https://bstackdemo.com/checkout"))
		{
			test.pass("Checkout button clicked successfully");
		}
		else
		{
			String screenshotname="Checkout button";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss" + screenshotname + ".png");
			test.fail("Failed in clicking checkout button");
			Assert.fail("fail to click");
		}
	}
	
	@Test(priority=7)
	public void searchverification()throws IOException,InterruptedException
	{
		
		test=extent.createTest("search validation");
		prod=new bstackproduct(driver);
		prod.navigateback();
		prod.searchvalidation();

		List<WebElement> title = prod.producttitle();
		
		System.out.println("Total no of products:" +title.size());
		
		for(int i=0;i<title.size();i++)
		{
			System.out.println("Product-"+(i+1));
			System.out.println("Title- "+title.get(i).getText());
			System.out.println("-------------");
		}
		if(title.size()==7)
		{
			test.pass("All products are displayed successfully");
		}
		else
		{
			String screenshotname="Product Details";
			bstackreport.screenshotMethod(driver, screenshotname);
			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotname + ".png");
			test.fail("Failed in fetching the searched product");
			Assert.fail("product searching failed");
		}
	}
	

}
