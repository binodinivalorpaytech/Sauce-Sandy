package pages;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // <--- Required to initialize @FindBy elements
    }

    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(xpath="//button[@type='submit']")
    private WebElement loginButton;

   /* public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }*/
    public void enterUsername(String username) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(usernameField)); // Wait until visible

        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /* public void clickLogin() {
        loginButton.click();
    }*/
    
    public void clickLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }
}



/*public class LoginPage {
	WebDriver driver;
	
	

	    public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
	    	this.driver=driver;
	}


		@FindBy(name = "username")
	    WebElement usernameField;
//username
	    @FindBy(name = "password")
	    WebElement passwordField;
//password
	    @FindBy(xpath = "//button[contains(text(),'LOGIN')]")
	    WebElement loginButton;

	    public void enterUsername(String username) {
	        usernameField.clear();
	        usernameField.sendKeys(username);
	    }

	    public void enterPassword(String password) {
	        passwordField.clear();
	        passwordField.sendKeys(password);
	    }

	    public void clickLogin() {
	        loginButton.click();
	        
	    }
	    
	}*/



