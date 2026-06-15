package seleniumWebDrivers.day28;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HandleBrowserWindow {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.findElement(By.linkText("OrangeHRM, Inc")).click();

        Set<String> windowIds = driver.getWindowHandles();


        List<String> windowIdsList = new ArrayList<>(windowIds);

        String parentId = windowIdsList.get(0);
        String childId = windowIdsList.get(1);

        System.out.println(driver.getTitle());  //parent title

        // switch to child window
        driver.switchTo().window(childId);
        System.out.println(driver.getTitle());  // child window title

        // switch to parent window
        driver.switchTo().window(parentId);
        System.out.println(driver.getTitle());  // parent window title




    }
}
