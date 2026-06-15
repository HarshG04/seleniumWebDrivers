package seleniumWebDrivers.day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();

        //get(url) - opens the url on the browser
        driver.get("https://youtube.com");

        //getTitle() - returns title of the page
        System.out.println(driver.getTitle());

        //getCurrentUrl() - returns URL of the page
        System.out.println(driver.getCurrentUrl());

        //getPageSource()- returns source code of the page
        //System.out.println(driver.getPageSource());

        //getWindowHandle() - returns ID of the single Browser window
//        String windowid=driver.getWindowHandle();
//        System.out.println("Window ID:"+ windowid);

        //getWindowHandles() - retuns ID's of the multiple browser windows

//        driver.findElement(By.linkText("OrangeHRM, Inc")).click(); // this will opens new browser window
//
        Set<String> windowids=driver.getWindowHandles();
        System.out.println(windowids); //[495D26972EA78583B6AC4278855D6EA0, EA208DEDD8103214FE92B755519C704D]

    }

}

