package seleniumWebDrivers.day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XPathLocators {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/index.html");

        // XPath With single attribute
        // driver.findElement(By.xpath("//*[@href=\"cart.html\"]")).click();

        //xPath with multiple attribute
        driver.findElement(By.xpath("//*[@data-toggle=\"modal\"][@data-target=\"#logInModal\"]")).click();

        // xPath with 'and' 'or' operator
        //input[@name='search' and @placeholder='Search']
        //input[@name='search' or @placeholder='Search']


    }
}
