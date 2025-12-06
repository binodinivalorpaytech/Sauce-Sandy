package utilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.LoginPage;

public class hooks {
	  public static WebDriver driver;
	    LoginPage loginPage;
	    @Before
	    public void setUp() {
	        DriverFactory.getDriver();  // Launch browser
	        System.setProperty("webdriver.chrome.driver", "Drivers\\chromedriver.exe");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://vpuat.valorpaytech.com/login");

	        // Perform login
	        loginPage = new LoginPage(driver);
	        loginPage.enterUsername("Binodini");
	        loginPage.enterPassword("Valor@79");
	        loginPage.clickLogin();
	    }

	    @After
	    public void tearDown() {
	        DriverFactory.quitDriver();  // Close browser
	    }
	}



