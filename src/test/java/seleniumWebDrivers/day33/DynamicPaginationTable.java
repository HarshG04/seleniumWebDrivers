package seleniumWebDrivers.day33;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DynamicPaginationTable {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\Users\\2494393\\AppData\\Local\\Google\\Chrome\\SeleniumProfile");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);
        try{
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
            driver.get("https://demo.opencart.com/TlbeVW/");
    //        driver.findElement(By.id("input-username")).sendKeys("demo");
    //        driver.findElement(By.id("input-password")).sendKeys("demo");
            driver.findElement(By.tagName("button")).click();

            driver.findElement(By.partialLinkText("Customers")).click();
            driver.findElement(By.xpath("//ul[@id='collapse-5']/li[1]")).click();

            String pageDetails = driver.findElement(By.xpath("//ul[@class='pagination']/parent::div/following-sibling::div")).getText();
            int noOfPages = Integer.parseInt(pageDetails.substring(pageDetails.indexOf('(')+1,pageDetails.indexOf("Pages")-1));
            System.out.println("No of pages: "+noOfPages);

            Actions act = new Actions(driver);
            for(int i=1;i<=5;i++){
                if(i>1) {
                    System.out.println("Clicking on page: " + String.valueOf(i)+"");
                    WebElement btn = driver.findElement(By.xpath("//ul[@class='pagination']//*[text()=" + i + "]"));
                    act.click(btn).build().perform();
                    Thread.sleep(2000);
                }

                //reading page table data
                int rows = driver.findElements(By.xpath("//table/tbody/tr")).size();
                System.out.println("Data from page: "+i+"\n");
                for(int row=1;row<=rows;row++){
//                    System.out.println("Row data: "+row);
//                    for(int col=2;col<=3;col++){
//                        System.out.print(driver.findElement(By.xpath("//table/tbody/tr["+row+"]/td["+col+"]")).getText()+" -- ");
//                    }
                    String name = driver.findElement(By.xpath("//table/tbody/tr["+row+"]/td[2]")).getText();
                    String email = driver.findElement(By.xpath("//table/tbody/tr["+row+"]/td[3]")).getText();
                    System.out.println(name+"\t"+email);
                }

            }



        }
        finally {
            Thread.sleep(3000);
            driver.quit();
        }


    }
}
