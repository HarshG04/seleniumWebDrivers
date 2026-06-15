package seleniumWebDrivers.day30;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingAlertsUsingExplicitWait {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));  //explicit wait declaration
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());


    }
}
