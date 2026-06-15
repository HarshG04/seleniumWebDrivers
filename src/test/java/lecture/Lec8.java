package lecture;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Lec8 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://books-pwakit.appspot.com/");

        driver.manage().window().maximize();
        // driver.findElement(By.id("input")).sendKeys("Selenium");

        SearchContext parentnode=  driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
        parentnode.findElement(By.id("input")).sendKeys("Selenium");
    }
}
