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

public class DemoSauceCart {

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

        // Create screenshots folder if not exists
        Files.createDirectories(new File("D:\\Java Projects\\DemoSauce\\Screenshots").toPath());

        // -----------------------------
        // 1. Add Single Product to Cart
        // -----------------------------
        WebElement addBackpack = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart-sauce-labs-backpack")));
        addBackpack.click();
        Thread.sleep(1000);

        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        if (cartCount.equals("1")) {
            System.out.println("PASS: Single product added to cart successfully");
        } else {
            System.out.println("FAIL: Single product not added correctly");
        }

        // Screenshot
        File screenshot1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(screenshot1.toPath(), new File("D:\\Java Projects\\DemoSauce\\Screenshots\\Cart_SingleProduct.png").toPath());

        // -----------------------------
        // 2. Add Multiple Products to Cart
        // -----------------------------
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
        Thread.sleep(1000);

        cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        if (cartCount.equals("3")) {
            System.out.println("PASS: Multiple products added to cart successfully");
        } else {
            System.out.println("FAIL: Multiple products not added correctly");
        }

        // Screenshot
        File screenshot2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(screenshot2.toPath(), new File("D:\\Java Projects\\DemoSauce\\Screenshots\\Cart_MultipleProducts.png").toPath());

        // -----------------------------
        // 3. Remove a Product from Cart
        // -----------------------------
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();
        Thread.sleep(1000);

        cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        if (cartCount.equals("2")) {
            System.out.println("PASS: Product removed from cart successfully");
        } else {
            System.out.println("FAIL: Product removal failed");
        }

        // Screenshot
        File screenshot3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(screenshot3.toPath(), new File("D:\\Java Projects\\DemoSauce\\Screenshots\\Cart_RemoveProduct.png").toPath());

        // -----------------------------
        // 4. Open Cart Page to Verify
        // -----------------------------
        driver.findElement(By.className("shopping_cart_link")).click();
        Thread.sleep(1000);

        int itemsInCart = driver.findElements(By.className("cart_item")).size();
        if (itemsInCart == 2) {
            System.out.println("PASS: Cart page shows correct number of items");
        } else {
            System.out.println("FAIL: Cart page items mismatch");
        }

        // Screenshot
        File screenshot4 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(screenshot4.toPath(), new File("D:\\Java Projects\\DemoSauce\\Screenshots\\Cart_PageVerification.png").toPath());

        driver.quit();
    }
}