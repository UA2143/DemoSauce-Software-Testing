import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.nio.file.Files;
import java.time.Duration;

public class DemoSauceCheckout {

    public static void main(String[] args) throws Exception {

        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login first
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);

        // Add product to cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Thread.sleep(1000);

        // Create screenshots folder if not exists
        Files.createDirectories(new File("D:\\Java Projects\\DemoSauce\\Screenshots").toPath());

        // -----------------------------
        // 1. Checkout with valid info
        // -----------------------------
        driver.findElement(By.className("shopping_cart_link")).click();
        Thread.sleep(1000);

        driver.findElement(By.id("checkout")).click();

        // Enter valid checkout info
        driver.findElement(By.id("first-name")).sendKeys("John");
        driver.findElement(By.id("last-name")).sendKeys("Doe");
        driver.findElement(By.id("postal-code")).sendKeys("12345");
        driver.findElement(By.id("continue")).click();

        // Verify if Checkout Overview page is displayed
        Thread.sleep(1000);
        if (driver.findElements(By.id("finish")).size() > 0) {
            System.out.println("PASS: Checkout overview displayed for valid info");
        } else {
            System.out.println("FAIL: Checkout overview not displayed");
        }

        // Screenshot
        File screenshot1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(screenshot1.toPath(), new File("D:\\Java Projects\\DemoSauce\\Screenshots\\Checkout_ValidInfo.png").toPath());

        // Finish Order
        driver.findElement(By.id("finish")).click();
        Thread.sleep(1000);

        if (driver.findElements(By.className("complete-header")).size() > 0) {
            System.out.println("PASS: Order completed successfully");
        } else {
            System.out.println("FAIL: Order not completed");
        }

        // Screenshot
        File screenshot2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(screenshot2.toPath(), new File("D:\\Java Projects\\DemoSauce\\Screenshots\\Checkout_OrderComplete.png").toPath());

        // -----------------------------
        // 2. Checkout with missing info (negative test)
        // -----------------------------
        driver.findElement(By.id("back-to-products")).click();
        driver.findElement(By.id("shopping_cart_container")).click();
        driver.findElement(By.id("checkout")).click();

        // Leave fields empty
        driver.findElement(By.id("first-name")).clear();
        driver.findElement(By.id("last-name")).clear();
        driver.findElement(By.id("postal-code")).clear();
        driver.findElement(By.id("continue")).click();

        Thread.sleep(1000);

        if (driver.findElements(By.cssSelector("h3[data-test='error']")).size() > 0) {
            System.out.println("PASS: Proper error displayed for missing checkout info");
        } else {
            System.out.println("FAIL: Error not displayed for missing info");
        }

        // Screenshot
        File screenshot3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(screenshot3.toPath(), new File("D:\\Java Projects\\DemoSauce\\Screenshots\\Checkout_MissingInfo.png").toPath());

        // -----------------------------
        // 3. Checkout with invalid data (BUG test)
        // -----------------------------

        driver.findElement(By.id("first-name")).clear();
        driver.findElement(By.id("last-name")).clear();
        driver.findElement(By.id("postal-code")).clear();

        // Enter invalid values
        driver.findElement(By.id("first-name")).sendKeys("12345");
        driver.findElement(By.id("last-name")).sendKeys("67890");
        driver.findElement(By.id("postal-code")).sendKeys("ABCDE");

        driver.findElement(By.id("continue")).click();

        Thread.sleep(1000);

        // If system proceeds to overview page, it's a bug
        if (driver.findElements(By.id("finish")).size() > 0) {
            System.out.println("BUG: System accepted invalid input (numbers in name, letters in ZIP)");

            File screenshotBug = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(screenshotBug.toPath(),
                    new File("D:\\Java Projects\\DemoSauce\\Screenshots\\Checkout_InvalidData_BUG.png").toPath());

        } else if (driver.findElements(By.cssSelector("h3[data-test='error']")).size() > 0) {
            System.out.println("PASS: Invalid input correctly rejected by system");
        } else {
            System.out.println("WARNING: Unexpected behavior detected");
        }

        driver.quit();
    }
}
