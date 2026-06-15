package lecture;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Lec4 {
    public static void main(String[] args) {
        //action class is used to interact with mouse and keyboard
        //right click - context click
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
//
//        WebElement btnElement = driver.findElement(By.xpath("//span[text()='right click me']"));
//        Actions act = new Actions(driver);
//
//        // whenever we are using actions class we have to use build().perform()
//        act.contextClick(btnElement).build().perform();
//        System.out.println("Complete");


//        WebDriver driver = new ChromeDriver();
//        driver.get("https://text-compare.com");
//        WebElement src = driver.findElement(By.id("inputText1"));
//        WebElement trg = driver.findElement(By.id("inputText2"));
//
//        Actions act = new Actions(driver);
//        src.sendKeys("qwerty");
//
//        // select all text ctrl+A
//        act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).build().perform();
//        // copy all ctrl+C
//        act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).build().perform();
//        //tab
//        act.keyDown(Keys.TAB).keyUp(Keys.TAB).build().perform();
//        //paste
//        act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).build().perform();
//
//        driver.findElement(By.id("compareButton")).click();



        WebDriver driver=new ChromeDriver();
        driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
        driver.manage().window().maximize();

        WebElement minSlide=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
        System.out.println(minSlide.getLocation());

        Actions act=new Actions(driver);
        act.dragAndDropBy(minSlide,150,0).build().perform();


        WebElement maxSlide=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[2]"));
        System.out.println(maxSlide.getLocation());

//        Actions act=new Actions(driver);
//        act.dragAndDropBy(maxSlide,-300,0).build().perform();

    }
}
