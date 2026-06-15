package lecture;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;

public class a4 {
    public static void main(String[] args) {

        // nested iframe
//        WebDriver driver = new ChromeDriver();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://demo.automationtesting.in/Frames.html");
//
//        driver.findElement(By.xpath("//a[@href='#Multiple']")).click();
//        WebElement parentFrame = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
//        driver.switchTo().frame(parentFrame);
//        WebElement childFrame = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
//        driver.switchTo().frame(childFrame);
//        driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("demo txt");



        // multiwindow
        WebDriver driver = new ChromeDriver();
        driver.get("https://ganeshsadagopan.github.io/HandleWindows/");

        String mainWindow = driver.getWindowHandle();
        System.out.println(driver.getCurrentUrl());

        driver.findElement(By.xpath("//button[text()='Open New Window']")).click();
        driver.switchTo().window(new ArrayList<>(driver.getWindowHandles()).get(1));
        driver.get("https://facebook.com");
        System.out.println(driver.getCurrentUrl());
//        driver.close();

        driver.switchTo().window(mainWindow);
        driver.findElement(By.xpath("//button[text()='Open New Tab']")).click();
        driver.switchTo().window(new ArrayList<>(driver.getWindowHandles()).get(2));
        driver.get("https://youtube.com");
        System.out.println(driver.getCurrentUrl());
//        driver.close();

        driver.switchTo().window(mainWindow);
        driver.findElement(By.xpath("//button[text()='Open New Browser']")).click();
        driver.switchTo().window(new ArrayList<>(driver.getWindowHandles()).get(3));
        driver.get("https://wikipedia.com");
        System.out.println(driver.getCurrentUrl());

        driver.switchTo().window(mainWindow);
        System.out.println(driver.getCurrentUrl());



    }
}
