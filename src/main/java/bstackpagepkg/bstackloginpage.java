package bstackpagepkg;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class bstackloginpage {
	WebDriver driver;
    WebDriverWait wait;

    public bstackloginpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(id = "username")
    public WebElement username;
    
    @FindBy(id="react-select-2-option-0-0")
    public WebElement useroption;

    @FindBy(id = "password")
    public WebElement password;
    
    @FindBy(id="react-select-3-option-0-0")
    public WebElement passoption; 

    @FindBy(id = "login-btn")
    public WebElement login;

    public void loginverify() {

        // Click username dropdown
        wait.until(ExpectedConditions.elementToBeClickable(username)).click();

        // Select username
         wait.until(ExpectedConditions.elementToBeClickable(useroption) );
        useroption.click();

        // Click password dropdown
        wait.until(ExpectedConditions.elementToBeClickable(password)).click();

        // Select password
        wait.until(
            ExpectedConditions.elementToBeClickable(passoption));
        passoption.click();

        // Click login
        login.click();
    }
	}
	
	
	



