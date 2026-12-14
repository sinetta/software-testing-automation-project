package bstacktestpkg;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import bstackbasepkg.bstackbase;
import bstackbasepkg.bstackreport;
import bstackpagepkg.bstackhomepage;
import bstackpagepkg.bstackloginpage;
import bstackutilitypkg.bstackexcelutil;



public class bstacklogintest extends bstackbase{
	
bstackloginpage log;
bstackhomepage home;
	
	
	//DATA PROVIDER
	
//	@DataProvider(name="loginData")
//	public Object[][] getData() throws Exception {
//		
//		String path="C:\\Users\\admin\\Downloads\\stackdata.xlsx";
//		return bstackexcelutil.getTestData(path, "Sheet1");
//	}
//	
//	
//	// LOGIN TEST
//	
//	@Test(dataProvider="loginData",priority=1)
//	
//	public void logintest(String users,String password) throws InterruptedException, IOException {
//		
//		
//		
//		test = extent.createTest("Login Test - " + users);
//		
//		log= new bstackloginpage (driver);
//		home=new bstackhomepage(driver);
//		home.signinclick();
//		log.loginverify(users,password);
//		
//		System.out.println("Executed for: " + users);
//		
//		String currentUrl=driver.getCurrentUrl();
//		
//		if(currentUrl.equals("https://bstackdemo.com/?signin=true")) {
//			test.pass("Login successful for: " + users);
//		}
//		
//		else {
//			String screenshotName ="LoginFailed_" + users;
//			bstackreport.screenshotMethod(driver, screenshotName);
//			test.addScreenCaptureFromPath("C:\\Users\\admin\\eclipse\\java-2026-09\\BSTACKDEMO\\Reportss\\" + screenshotName + ".png");
//			test.fail("Login failed for: " + users);
//			Assert.fail("login test failed");
//		}
//	}
	
     @Test
       public void loginverify() throws InterruptedException
     {

       bstackhomepage home=new bstackhomepage(driver);
       bstackloginpage log= new bstackloginpage(driver);
       home.signinclick();
       log.loginverify();
}
}
	


