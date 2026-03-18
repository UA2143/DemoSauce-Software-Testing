
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.nio.file.Files;
import java.time.Duration;

public class DemoSauceLogout {

    public static void main(String[] args) throws Exception {
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("start-maximized");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            // 1. Login
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Wait for inventory page to load
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
            System.out.println("PASS: Login successful");

            // 2. Open Menu
            wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn"))).click();

// Wait until logout button appears
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));

// Force click using JavaScript
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("document.getElementById('logout_sidebar_link').click();");

            System.out.println("PASS: Logout button clicked");

// Wait for login page
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
            System.out.println("PASS: Logout successful");


            // Screenshot after logout
            File screenshotLogout = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.createDirectories(new File("D:\\Java Projects\\DemoSauce\\Screenshots").toPath());
            Files.copy(screenshotLogout.toPath(),
                    new File("D:\\Java Projects\\DemoSauce\\Screenshots\\Logout_Page.png").toPath());

            Thread.sleep(3000);
            // 3. Verify inventory page is blocked after logout
            driver.get("https://www.saucedemo.com/inventory.html");
            Thread.sleep(2000);

            if(driver.findElements(By.id("user-name")).size() > 0) {
                System.out.println("PASS: Inventory page blocked after logout (redirected to login)");
            } else {
                System.out.println("FAIL: Inventory page accessible after logout");
                }


        } catch (Exception e) {
            System.out.println("FAIL: Exception occurred - " + e.getMessage());
        } finally {
            Thread.sleep(5000);
            driver.quit();
        }
    }
}