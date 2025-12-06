package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


	/*public class BaseTest {
	    public WebDriver driver;

	  
		public void initializeAndLogin() {
			// TODO Auto-generated method stub
			System.setProperty("webdriver.chrome.driver", "Drivers\\chromedriver.exe");

		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://vpuat.valorpaytech.com/login");

		        LoginPage login = new LoginPage(driver);
		        login.enterUsername("Binodini");
		        login.enterPassword("Valor@79");
		        login.clickLogin();
			
		}
	}*/
	



	public class BaseTest {
	    protected WebDriver driver;

	    public void initializeAndLogin() {
	        System.setProperty("webdriver.chrome.driver", "Drivers\\chromedriver.exe");

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://vpuat.valorpaytech.com/login");

	        LoginPage login = new LoginPage(driver);
	        login.enterUsername("Binodini");
	        login.enterPassword("Valor@79");
	        login.clickLogin();
	    }

	    public WebDriver getDriver() {
	        return driver;
	    }
	}


