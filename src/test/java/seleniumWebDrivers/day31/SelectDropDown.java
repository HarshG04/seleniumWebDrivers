package seleniumWebDrivers.day31;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class SelectDropDown {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement drpDwnEle = driver.findElement(By.id("country"));
        Select drpDwnSelect = new Select(drpDwnEle);

        // drpDwnSelect.selectByVisibleText("France");
        //drpDwnSelect.selectByValue("uk");
        //drpDwnSelect.selectByIndex(5);

//        driver.findElement(By.xpath("//option[@value='japan']")).click();

        //capture the options from the dropdown
        List<WebElement> options = drpDwnSelect.getOptions();
        System.out.println("No of options: "+options.size());

    }
}
