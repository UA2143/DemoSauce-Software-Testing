//TC0001 TC0002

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

public class DemoSauceLogin {

    public static void main(String[] args) throws Exception {

        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");

        WebDriver driver = new ChromeDriver(options);

        String[][] credentials = {
                {"standard_user", "secret_sauce"}, // correct
                {"wrong_user", "wrong_pass"}       // incorrect
        };

        for (String[] cred : credentials) {

            driver.get("https://www.saucedemo.com/");
            Thread.sleep(2000);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement username = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
            username.clear();
            username.sendKeys(cred[0]);

            WebElement password = driver.findElement(By.id("password"));
            password.clear();
            password.sendKeys(cred[1]);

            driver.findElement(By.id("login-button")).click();

            Thread.sleep(2000);

            // Screenshot
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.createDirectories(new File("D:\\Java Projects\\DemoSauce\\Screenshots").toPath());

            String fileName = "SauceDemo_Login_" + cred[0] + ".png";

            Files.copy(
                    screenshot.toPath(),
                    new File("D:\\Java Projects\\DemoSauce\\Screenshots\\" + fileName).toPath()
            );

            // RESULT CHECKS

            if (driver.findElements(By.className("inventory_list")).size() > 0) {
                System.out.println("PASS: Correct login for user " + cred[0]);
            }
            else if (driver.findElements(By.cssSelector("h3[data-test='error']")).size() > 0) {
                System.out.println("REPORT: Invalid credentials for user " + cred[0]);
            }
            else {
                System.out.println("FAIL: System unable to determine login result for user " + cred[0]);
            }

            Thread.sleep(2000);
        }

        driver.quit();
    }
}