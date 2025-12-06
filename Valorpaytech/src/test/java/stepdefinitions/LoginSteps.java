package stepdefinitions;
import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import utilities.DriverFactory;


public class LoginSteps {
	WebDriver driver = DriverFactory.getDriver();
    @Given("User is on the Valor Paytech login page")
    public void user_is_on_the_valor_paytech_login_page() throws InterruptedException  {
    	
         driver.manage().window().maximize();
         driver.get("https://vpuat.valorpaytech.com/login");
         Thread.sleep(5000);
        System.out.println("Navigating to Valor Paytech login page...");
    }

    @When("User enters valid username and password")
    public void user_enters_valid_username_and_password() throws InterruptedException {
    	
    	 driver.findElement(By.id("username")).sendKeys("Binodini");
    	 Thread.sleep(1000);
         driver.findElement(By.id("password")).sendKeys("Valor@79");
         Thread.sleep(2000);
    }

    @When("Clicks the login button")
    public void clicks_the_login_button() throws InterruptedException {
      /*  driver.findElement(By.xpath("//button[@type='submit']")).click();
       Thread.sleep(5000);*/
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
       loginButton.click();
       Thread.sleep(5000);
    }
    
    

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() throws InterruptedException {
    	WebElement LogText = driver.findElement(By.xpath("(//div[@class='MuiTypography-root MuiTypography-subtitle2 css-ocybc9'])[1]"));

        // Verify the text
        Assert.assertEquals("LOGOUT", LogText.getText().trim());
        System.out.println("Login successful.");
        Thread.sleep(2000);
        DriverFactory.quitDriver();
        
        
    	
    	
    	 /*String currentUrl = driver.getCurrentUrl();
    	    System.out.println("Current URL: " + currentUrl);

    	    // Assertion to verify URL contains 'dashboard'
    	    Assert.assertTrue("Dashboard URL not loaded", currentUrl.contains("dashboard"));*/
    	
    	

        // Highlight it using JavaScript
       // JavascriptExecutor js = (JavascriptExecutor) driver;
       // js.executeScript("arguments[0].style.border='3px solid red'", LogText);
       // js.executeScript("arguments[0].style.backgroundColor='yellow'", LogText);

        //System.out.println("Text 'LOGOUT' is verified and highlighted.");
        
        
        
    }
}
