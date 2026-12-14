package bstackpagepkg;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class bstackcheckout {
	
WebDriver driver;
	
	
    @FindBy(className = "checkoutHeader-link")
    public WebElement logo;
	
	@FindBy(xpath="//*[@id=\"firstNameInput\"]")
	public WebElement fname;
	
	@FindBy(xpath="//*[@id=\"lastNameInput\"]")
	public WebElement lname;
	
	@FindBy(xpath="//*[@id=\"addressLine1Input\"]")
	public WebElement address;
	
	@FindBy(xpath="//*[@id=\"provinceInput\"]")
	public WebElement state;
	
	@FindBy(xpath="//*[@id=\"postCodeInput\"]")
	public WebElement postal;
	
	@FindBy(xpath="//*[@id=\"checkout-shipping-continue\"]")
	public WebElement submitbtn;
	
	
	public bstackcheckout(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	public WebElement logoverify()
	{
		return logo;
	}

	public void firstname(String name)
	{
		fname.sendKeys(name);
	}
	
	public void lastname(String name)
	{
		lname.sendKeys(name);
	}
	
	public void addressverify(String add)
	{
		address.sendKeys(add);
	}
	
	public void stateverify(String province)
	{
		state.sendKeys(province);
	}
	public void postalverify(String post)
	{
		postal.sendKeys(post);
	}
	public void enterkeypress()
	{
		postal.sendKeys(Keys.ENTER);
	}
	
	public void buttonverify()
	{
		submitbtn.click();
	}
	public void nullvalueverify()
	{
		submitbtn.click();
	}
	
	

}
