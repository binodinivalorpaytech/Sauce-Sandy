package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;



public class AddNewCustomer {
   // static LoginPage loginPage;

    public static void main(String[] args) throws InterruptedException {
    	
        BaseTest baseTest = new BaseTest();
        Thread.sleep(5000);
        baseTest.initializeAndLogin(); // Login and launch browser
        WebDriver driver = baseTest.getDriver(); // Get driver from BaseTest
        

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1449pby'])[1]")));

            // Click on "User Management"
            WebElement userManagementMenu = driver.findElement(By.xpath("(//a[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding css-1449pby'])[1]"));
            Thread.sleep(2000);
            userManagementMenu.click();
           
            
            // Click on "Add Customer"
            /*WebElement addCustomerOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Add Customer')]")));
            addCustomerOption.click();

            // Verify that Add Customer screen loaded
            WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h1[contains(text(),'Add Customer')]")));

            if (header.isDisplayed()) {
                System.out.println("✅ 'Add Customer' screen is displayed.");
            } else {
                System.out.println("❌ 'Add Customer' screen not found.");
            }*/

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}


























