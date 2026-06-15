package seleniumWebDrivers.day29;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingCheckBox {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com");

        //1. select check box
//        driver.findElement(By.xpath("//input[@id='sunday']")).click();

        //2. count the number of checkbox
        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        System.out.println("No. of checkboxes: "+checkboxes.size());

        //3. select all the checkboxes
        for(WebElement checkbox : checkboxes) checkbox.click();


        driver.quit();

    }
}
