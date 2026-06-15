package seleniumWebDrivers.day27;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitlyWaitCmd {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        // explicit wait declaration
        WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        //usage of explicit wait
        // until returns WebElement
        // if ExpectedCondition will be true then the until method will return WebElement
        WebElement nameInput = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
        nameInput.sendKeys("Admin");

        WebElement passInput = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
        passInput.sendKeys("admin123");

        WebElement submitBtn = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
        submitBtn.click();


    }

}
