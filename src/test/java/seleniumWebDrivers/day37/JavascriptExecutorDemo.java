package seleniumWebDrivers.day37;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
//        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement nameInput = driver.findElement(By.id("name"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
//        JavascriptExecutor js = driver;

        //passing the text into inputBox - alternate of sendKeys
        js.executeScript("arguments[0].setAttribute('value','Harsh')",nameInput);   //nameInput.setAttribute('value','Harsh')
        //js.executeScript("arguments[0].value='harsh'",nameInput);   //nameInput.value='harsh'

        WebElement maleRadio = driver.findElement(By.id("male"));

        js.executeScript("arguments[0].click();",maleRadio);    //maleRadio.click();

    }
}
