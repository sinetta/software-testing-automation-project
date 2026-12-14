package bstackpagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class bstackhomepage {

	WebDriver driver;
	
	@FindBy(xpath="//*//*[@id=\"__next\"]/div/div/div[1]/div/div/div[1]/a/img")
	public WebElement logo;
	
	@FindBy(xpath="//*[@id=\"signin\"]")
	public WebElement signin;
	
	
	
	public bstackhomepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	public WebElement logoverification()
	{
		return logo;
	}
	public void signinclick()
	{
		signin.click();
	}
	

	
}
