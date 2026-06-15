package seleniumWebDrivers.day38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableAutomatedMsg {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.youtube.com/");

        String originalTitle = driver.getTitle();
        if(originalTitle.equals("YouTube")) System.out.println("test passed");
        else System.out.println("test failed");
//        driver.quit();
    }
}
