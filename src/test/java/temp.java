import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class temp {
    public static void main(String[] args) throws IOException {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://webapps.tekstac.com/OnlineShopping/");
//
//        String name = "carrot";
//        WebElement carrot = driver.findElement(By.xpath("//img[@id='"+name+"']/parent::div"));
//        WebElement target = driver.findElement(By.id("droppable"));
//
//        Actions action = new Actions(driver);
//        action.dragAndDrop(carrot,target).perform();
//
//        String quantity = "5";
//        int xOffSet = 0;
//        switch(quantity){
//            case "5" : xOffSet = -10;   break;
//            case "4" : xOffSet = -20;   break;
//            case "3" : xOffSet = -40;   break;
//            case "6" : xOffSet = 10;    break;
//            case "7" : xOffSet = 20;
//        }
//        WebElement slider = driver.findElement(By.id("myRange"));
//        action.dragAndDropBy(slider,xOffSet,0).perform();
//
//        String platform = "BigBasket.com";
//        Select select = new Select(driver.findElement(By.id("Platform")));
//        select.selectByValue(platform);
//        driver.findElement(By.id("quantityOK")).click();
//
//
//        driver.findElement(By.id("showBill")).click();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        WebElement bill = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("billShow")));
//        String billText = bill.getText();
//
//
//        driver.findElement(By.xpath("//p[@id='billShow']/h4")).getText();

        File file = new File("file.txt");
        Workbook wb = WorkbookFactory.create(file);
        Sheet sheet = wb.getSheet("sheet.xlx");






    }
}