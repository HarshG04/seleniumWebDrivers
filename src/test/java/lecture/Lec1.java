package lecture;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class Lec1 {
    public static void main(String[] args) throws InterruptedException {
//        driver.navigate().to(url); //read

//        driver.close() only close the current url page
//        driver.quit() will quit the all pages

        WebDriver driver = new ChromeDriver();
        driver.get("https://ganeshsadagopan.github.io/Selenium_practice/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        Thread.sleep(2000);
        driver.findElement(By.linkText("Register here")).click();
        driver.findElement(By.id("reg-username")).sendKeys("harsh");
        driver.findElement(By.id("reg-password")).sendKeys("12345");
        driver.findElement(By.id("reg-confirm")).sendKeys("12345");

        driver.findElement(By.xpath("//input[@value='Male']")).click();

        driver.findElement(By.xpath("//input[@value='Java']")).click();

        driver.findElement(By.id("reg-dob")).sendKeys("03-06-2026");

        driver.findElement(By.id("reg-address")).sendKeys("Coimbatore");

        driver.findElement(By.id("reg-file")).sendKeys("C:\\Users\\2494393\\Downloads\\XPath.pdf");

        WebElement s1 = driver.findElement(By.id("reg-category-single"));
        Select select = new Select(s1);
        select.selectByValue("Employee");

        driver.findElement(By.id("dropdownToggle")).click();
        driver.findElement(By.xpath("//div[@data-value='Movies']")).click();
        driver.findElement(By.xpath("//div[@data-value='Clothing']")).click();
        driver.findElement(By.id("dropdownToggle")).click();

        driver.findElements(By.xpath("//button[@type='submit']")).get(1).click();


    }
}
