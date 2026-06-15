package seleniumWebDrivers.day32;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class StaticTables {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().minimize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");

        // 1.find the number of rows
        int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
        System.out.println("no of rows: "+rows);    //7

        //2. find the number of columns
        int cols = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
        System.out.println("no of columns: "+cols); //4

        // 3.read data from specific row and column (ex: 5th row n 1st column)
        String data = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
//        System.out.println("Data: "+data);

        //4. read data from all row and column
//        for(int i=2;i<=rows;i++){
//            for(int j=1;j<=cols;j++){
//                System.out.print(driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]//td["+j+"]")).getText()+" -- ");
//            }
//            System.out.println();
//        }

        // 5.print book names whos author is Mukesh
        String authorName = "Mukesh";
         // method 1
//        List<WebElement> authors = driver.findElements(By.xpath("//table[@name='BookTable']//tr[td]"));
//        for(WebElement author : authors){
//            if(author.findElement(By.xpath(".//td[2]")).getText().equals(authorName)){
//                System.out.println(author.findElement(By.xpath(".//td[1]")).getText());
//            }
//        }

        //method2
        List<WebElement> booksByMukesh = driver.findElements(By.xpath("//table[@name='BookTable']//td[text()='"+authorName+"']/preceding-sibling::td[1]"));
        for(WebElement book : booksByMukesh) System.out.println(book.getText());

        driver.quit();












    }
}
