package seleniumWebDrivers.day38;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.io.File;

public class CaptureScreenshots {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.opencart.com/");

        TakesScreenshot ts = (TakesScreenshot) driver;
        //1. full page screenshot

        //capturing the screenshot
        File file1 = ts.getScreenshotAs(OutputType.FILE);
        //storing the ss
        File targetFile1 = new File("C:\\Users\\2494393\\OneDrive - Cognizant\\Desktop\\Java-SDET\\Selenium\\seleniumWebDrivers\\src\\test\\java\\seleniumWebDrivers\\day38\\Images\\File1.png");
//        File targetFile1 = new File(System.getProperty("user.dir")+"\\Images\\File1.png");
        System.out.println(System.getProperty("user.dir"));
        file1.renameTo(targetFile1);

        //2. capturing the ss from a specific section/WebElement
        WebElement featureElement = driver.findElement(By.xpath("//*[@id=\"feature\"]/div[2]/div[3]"));
        File file2 = featureElement.getScreenshotAs(OutputType.FILE);
        File targetFile2 = new File("C:\\Users\\2494393\\OneDrive - Cognizant\\Desktop\\Java-SDET\\Selenium\\seleniumWebDrivers\\src\\test\\java\\seleniumWebDrivers\\day38\\Images\\File2.png");
        file2.renameTo(targetFile2);

        driver.quit();




    }
}
