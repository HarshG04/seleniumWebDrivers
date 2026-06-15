package lecture;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class a2 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Register.html");

        driver.findElement(By.xpath("//input[@type='text'][@placeholder='First Name']")).sendKeys("harsh");
        driver.findElement(By.xpath("//input[@type='text'][@placeholder='Last Name']")).sendKeys("goyal");
        driver.findElement(By.tagName("textarea")).sendKeys("Coimbatore");
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("harsh@test.com");
        driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("1234567890");
        driver.findElement(By.xpath("//input[@value='Male']")).click();
        driver.findElement(By.id("checkbox2")).click();

        driver.findElement(By.id("msdd")).click();
        driver.findElement(By.linkText("Hindi")).click();
        driver.findElement(By.linkText("English")).click();

        Select skills = new Select(driver.findElement(By.id("Skills")));
        skills.selectByValue("Java");

        driver.findElement(By.className("selection")).click();
        driver.findElement(By.xpath("//li[text()='India']")).click();

        Select year = new Select(driver.findElement(By.id("yearbox")));
        year.selectByValue("2004");
        Select month = new Select(driver.findElement(By.xpath("//select[@placeholder='Month']")));
        month.selectByValue("April");
        Select day = new Select(driver.findElement(By.id("daybox")));
        day.selectByValue("26");

        driver.findElement(By.id("imagesrc")).sendKeys("C:\\Users\\2494393\\Downloads\\XPath.pdf");

        driver.findElement(By.id("firstpassword")).sendKeys("12345");
        driver.findElement(By.id("secondpassword")).sendKeys("12345");

        driver.findElement(By.id("submitbtn")).click();









    }
}
