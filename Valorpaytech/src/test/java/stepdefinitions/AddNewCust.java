package stepdefinitions;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BaseTest;
import utilities.DriverFactory;

public class AddNewCust extends BaseTest {
	WebDriver driver = DriverFactory.getDriver();

	
	    @Given("user is on Add Customer page")
	    public void user_on_add_customer() {
	    	BaseTest baseTest = new BaseTest();
	    	baseTest.initializeAndLogin();
	         // login will run once
	        // continue with add customer logic
	    	//LoginPage();
	    }
	

	
	/*@Given("the user is on the Valor Paytech dashboard")
	public void user_is_on_dashboard() {
	    driver.get("https://vpuat.valorpaytech.com/app/dashboard");
	    // Add login if needed
//	}*/

	@When("the user clicks on {string}")
	public void user_clicks_on_menu(String menu) {
	    WebElement menuElement = driver.findElement(By.xpath("//div[@class='MuiGrid-root MuiGrid-item css-ba6j3k']//div[2]//button[1]"));
	    menuElement.click();
	}

	/*@When("the user selects {string}")
	public void user_selects_submenu(String submenu) {
	    WebElement submenuElement = driver.findElement(By.xpath("//div[@class='MuiGrid-root MuiGrid-item css-ba6j3k']//div[2]//button[2]"));
	    submenuElement.isDisplayed();
	}

	@Then("the {string} screen should be displayed")
	public void screen_should_be_displayed(String screenName) {
	    WebElement screenHeader = driver.findElement(By.xpath("//div[@class='MuiGrid-root MuiGrid-item css-ba6j3k']//div[2]//button[3]"));
	    Assert.assertTrue(screenHeader.isDisplayed());
	}*/
	
	@And("close the browser")
	public void close_the_browser(){
		driver.close();
		
	}


}
