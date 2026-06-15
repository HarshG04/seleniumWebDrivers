package seleniumWebDrivers.day28;

/*
    Assignment
    ----------
    https://testautomationpractice.blogspot.com/

    1) provide some string search for it
    2) count number of links
    3) click on each link using for loop
    4) get window ID's for every browser window
    5) close specific browser window
*/

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Assignment {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        //1



    }
}
