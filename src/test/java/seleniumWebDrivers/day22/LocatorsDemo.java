package seleniumWebDrivers.day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class LocatorsDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://youtube.com");

        // name
        WebElement searchBox = driver.findElement(By.name("search_query"));
        //passing the value to the searchBox
        // sendKeys()
        searchBox.sendKeys("Selenium Tutorial");
        // in single statement
        //driver.findElement(By.name("search_query")).sendKeys("Selenium Tutorial");

        // id
        Boolean isDisplayed = driver.findElement(By.id("logo-icon")).isDisplayed();
        System.out.println("Is Img Displayed: "+isDisplayed);

        // linkText and partialLinkText -- only for links
        // <a href="src"> linkText </a>

         // driver.findElement(By.linkText("Shorts")).click();   //linkText (preferable)

        // partialLinkText - instead of passing the whole text we can just pass the partial text
         driver.findElement(By.partialLinkText("scrip")).click();   // sub`scrip`tion

        // className // used to select a group of web elements
        List<WebElement> list = driver.findElements(By.className("style-scope"));
        System.out.println(list.size());

        //tagName   // used to select a group of web elements
        List<WebElement> list2 = driver.findElements(By.tagName("button"));
        System.out.println(list2.size());

    }
}