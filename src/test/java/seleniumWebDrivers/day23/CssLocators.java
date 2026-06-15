package seleniumWebDrivers.day23;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;
import java.util.Collections;

public class CssLocators {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\Users\\2494393\\AppData\\Local\\Google\\Chrome\\SeleniumProfile");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();

        //tag id    tag#id
//        driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-Shirts");
//        driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-Shirts");

        // tag class    tsg.className
        // driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Galaxy 6");
        // driver.findElement(By.cssSelector(".search-box-text")).sendKeys("Galaxy 6");

        // tag attribute
        // driver.findElement(By.cssSelector("input[placeholder=\"Search store\"]")).sendKeys("Nexon 77");
        // driver.findElement(By.cssSelector("[placeholder=\"Search store\"]")).sendKeys("Nexon 77");

        // tag class attribute  tag.className[attribute="value"]
        // driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("VodaPhone");
         driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("VodaPhone");

    }
}
