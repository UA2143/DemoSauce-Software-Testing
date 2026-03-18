/*import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class DemoSauceSorting {

    public static void main(String[] args) throws Exception {

        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            // 1. Open Website
            driver.get("https://www.saucedemo.com/");

            // 2. Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Wait for inventory page
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
            System.out.println("PASS: Login successful");

            // 3. Locate sorting dropdown
            Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));

            // 4. Select Price Low to High
            sortDropdown.selectByVisibleText("Price (low to high)");
            System.out.println("Sorting applied: Price Low → High");

            Thread.sleep(3000);

            // 5. Verify first product price
            String firstPrice = driver.findElement(By.className("inventory_item_price")).getText();
            System.out.println("First product price after sorting: " + firstPrice);

            if(firstPrice.contains("$7.99")) {
                System.out.println("PASS: Products sorted correctly by price");
            } else {
                System.out.println("FAIL: Products not sorted correctly");
            }

        } catch (Exception e) {
            System.out.println("FAIL: Exception occurred - " + e.getMessage());
        }

        finally {
            Thread.sleep(5000);
            driver.quit();
        }
    }
}*/

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class DemoSauceSorting {

    public static void main(String[] args) throws Exception {

        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            // 1. Open Website
            driver.get("https://www.saucedemo.com/");

            // 2. Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Wait for inventory page
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
            System.out.println("PASS: Login successful");

            // -------------------------------
            // TEST CASE 1: PRODUCT SORTING
            // -------------------------------

            Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));
            sortDropdown.selectByVisibleText("Price (low to high)");

            System.out.println("Sorting applied: Price Low → High");

            Thread.sleep(2000);

            String firstPrice = driver.findElement(By.className("inventory_item_price")).getText();
            System.out.println("First product price after sorting: " + firstPrice);

            if(firstPrice.contains("$7.99")) {
                System.out.println("PASS: Products sorted correctly by price");
            } else {
                System.out.println("FAIL: Products not sorted correctly");
            }

            // -------------------------------
            // TEST CASE 2: CART PERSISTENCE
            // -------------------------------

            // Add first product to cart
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            System.out.println("Product added to cart");

            // Refresh the page
            driver.navigate().refresh();
            Thread.sleep(2000);

            // Check cart badge
            String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();

            if(cartCount.equals("1")) {
                System.out.println("PASS: Cart item persisted after refresh");
            } else {
                System.out.println("FAIL: Cart item lost after refresh");
            }

        }

        catch (Exception e) {
            System.out.println("FAIL: Exception occurred - " + e.getMessage());
        }

        finally {
            Thread.sleep(5000);
            driver.quit();
        }
    }
}