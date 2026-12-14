package bstackpagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class bstackproduct {
	
WebDriver driver;

	@FindBy(xpath="//*[@id=\"__next\"]/div/div/div[1]/div/div/div[1]/a/img")
	public WebElement logo;
	
	@FindBy(xpath="//*[@id=\"__next\"]/div/div/div[1]/div/div/div[2]/div/input")
	public WebElement search;
	
	@FindBy(xpath="//*[@id=\"__next\"]/div/div/div[1]/div/div/div[2]/div/button")
	public WebElement searchbtn;
	
	@FindBy(css = "select")
	public WebElement drop;
	
	@FindBy(xpath="//*[@id=\"__next\"]/div/div/div[2]/div[2]/div[3]/div[3]")
	public WebElement continueshop;
	
	@FindBy(css = "div.shelf-item__buy-btn")
	public List<WebElement>cartbtn;
	 
	@FindBy(className = "float-cart__close-btn")
	public WebElement closecart;
	
	@FindBy(xpath="//*[@id=\"__next\"]/div/div/div[2]/span/span")
	public WebElement cartcount;
	
	@FindBy(className = "buy-btn")
	public WebElement checkoutbtn;
	
	@FindBy(xpath="//p[@class='shelf-item__title']")
	public List<WebElement> title;
	
	@FindBy(xpath="//div[@class='val']")
	public List<WebElement> price;
	
	@FindBy(xpath="//span[@class='MuiIconButton-label']")
	public List<WebElement>wishlist;
	
	@FindBy(xpath="//*[@id=\"__next\"]/div[1]/div/h2/a")
	public WebElement navback;
	
//	@FindBy(xpath="//*[@id=\"1\"]/div[4]")
//	public WebElement firstcart;
	
	public  bstackproduct(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public WebElement logoverification()throws InterruptedException
	{
		Thread.sleep(5000);
		return logo;
	}
	
	public void searchvalidation()throws InterruptedException
	{
		Thread.sleep(5000);
		search.sendKeys("samsung");
		searchbtn.click();
	}
	
	public void dropdownverification()throws InterruptedException
	{
		WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(10));
		waits.until(ExpectedConditions.elementToBeClickable(drop));
		
		Select ob = new Select(drop);
		
		ob.selectByValue("highestprice");
	}
	

	public List<WebElement> producttitle()throws InterruptedException
	{
		Thread.sleep(5000);
		return title;
	}
	
	
	public List<WebElement> productprice()throws InterruptedException
	{
		Thread.sleep(5000);
		return price;
	}
	public void continueshopping()throws InterruptedException
	{
		Thread.sleep(5000);
		continueshop.click();
	}
	
	
	
	public void additemstocart() throws InterruptedException
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    int count = cartbtn.size();
		    System.out.println("Total products: " + count);
		    for(int i = 0; i < count; i++)
		    {
		        // Wait for the Add to Cart button
		        wait.until(ExpectedConditions.elementToBeClickable(cartbtn.get(i)));
                cartbtn.get(i).click();
		        System.out.println("Product " + (i+1) + " added");
		        // Close cart using JavaScript to avoid header interception
		        if(closecart.isDisplayed())
		        {
		            JavascriptExecutor js = (JavascriptExecutor) driver;
		            js.executeScript("arguments[0].click();", closecart);
		            wait.until(ExpectedConditions.invisibilityOf(closecart));
		        }
		    }
		 
		
	}
	
	public String getcartcount()throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(cartcount));
	    return cartcount.getText();
	}
	 
	public void checkoutbuttonvalidation()throws InterruptedException
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		    wait.until(ExpectedConditions.elementToBeClickable(checkoutbtn));
		checkoutbtn.click();
	}
	
	public void navigateback()throws InterruptedException
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		    wait.until(ExpectedConditions.elementToBeClickable(navback));
		navback.click();
	}
	
	public void addonecart()
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		    wait.until(d -> cartbtn.size() > 0);

		    wait.until(ExpectedConditions.elementToBeClickable(cartbtn.get(0)));
		    cartbtn.get(0).click();
	}
	

}
