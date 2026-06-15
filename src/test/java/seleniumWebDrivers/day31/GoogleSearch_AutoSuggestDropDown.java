package seleniumWebDrivers.day31;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class GoogleSearch_AutoSuggestDropDown {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://google.com");

        driver.findElement(By.name("q")).sendKeys("Selenium");  //search box

        List<WebElement> options = driver.findElements(By.xpath("//ul[@role='listbox']//div[@role='option']"));

        System.out.println("No of options: "+options.size());

        for(WebElement option : options){
            if(option.getText().equals("selenium")) option.click();
        }

    }
}
