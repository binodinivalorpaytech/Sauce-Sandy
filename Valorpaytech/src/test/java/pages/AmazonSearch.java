package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearch {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in/");  
	WebElement Search = driver.FindElement(By.id("//input[@id='twotabsearchtextbox']"));
	Search.sendKey("iphone 16 256");
	Search.sendKeys(Keys.RETURN);
	
	driver.findElements(By.xpath("//span[@class='a-size-medium a-color-base a-text-normal'])"));
	for product in products[:10]:
		print(product.text)
		
}
