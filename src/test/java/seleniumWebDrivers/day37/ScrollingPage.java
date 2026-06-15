package seleniumWebDrivers.day37;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.worldometers.info/geography/flags-of-the-world/");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        //1. scroll page using pixels
//        js.executeScript("window.scrollTo(0,700);");     //window.scrollTo(x,y)  target position of x n y
//        js.executeScript("window.scrollBy(0,3000);");     //window.scrollBy(x,y)  currX+x, currY+y

        //2. scroll page till target element
//        WebElement target = driver.findElement(By.xpath("//*[@id=\"page-content\"]/div/div/div[1]/div[2]/div/div[90]"));    //Kenya
//        js.executeScript("arguments[0].scrollIntoView()",target);

        //3. scroll till end of the page
        js.executeScript("window.scrollBy(0,document.body.scrollHeight);");
        System.out.println(js.executeScript("return window.pageYOffset;"));

        Thread.sleep(2000);
        //4. scroll upto strat of the page
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight);");
        System.out.println(js.executeScript("return window.pageYOffset;"));


    }
}
