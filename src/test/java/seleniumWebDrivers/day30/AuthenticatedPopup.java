package seleniumWebDrivers.day30;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticatedPopup {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        // to bypass the Authentication popup or alert we have to give the credentials using the url
        //syntex
        //https://username:password@the-internet.herokuapp.com/basic_auth

        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
    }
}
