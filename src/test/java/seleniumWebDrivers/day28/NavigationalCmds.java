package seleniumWebDrivers.day28;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class NavigationalCmds {
    public static void main(String[] args) throws MalformedURLException {
        WebDriver driver = new ChromeDriver();

//        driver.get("https://wikipedia.org");

//        driver.navigate().to("https://wikipedia.org");  // as string
//        URL url = new URL("https://medium.com");
//        driver.navigate().to(url);      //// as url object

        driver.navigate().to("https://wikipedia.org");
        driver.navigate().to("https://medium.com");

        driver.navigate().back();
        System.out.println(driver.getCurrentUrl());
        driver.navigate().forward();
        System.out.println(driver.getCurrentUrl());

        driver.navigate().refresh();


    }
}
