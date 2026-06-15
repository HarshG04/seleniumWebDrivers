package seleniumWebDrivers.day30;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingAlerts {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        //1. normal alert with ok btn
        // driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        // Thread.sleep(2000);
        // Alert alert = driver.switchTo().alert();
        // alert.accept();

        // driver.switchTo().alert().accept();
        // driver.switchTo().alert().dismiss();    //somehow this is also working

        //2. confirm with ok and cancel btn
        // driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        // Thread.sleep(2000);

        // driver.switchTo().alert().accept();    // ok btn
        // driver.switchTo().alert().dismiss();     //cancel btn

        //3. Prompt alert - Input Box
        // driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        // Thread.sleep(2000);

        // Alert prompt = driver.switchTo().alert();    // ok btn
        // prompt.sendKeys("how are you");
        // System.out.println(prompt.getText());   //  I am a JS prompt
        // prompt.accept();

        // prompt.dismiss();





        Thread.sleep(2000);
        driver.quit();
    }
}
