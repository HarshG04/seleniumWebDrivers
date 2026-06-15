package seleniumWebDrivers.day37;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUploadDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");


        //uploading single file
        //driver.findElement(By.id("filesToUpload")).sendKeys("C:\\Users\\2494393\\OneDrive - Cognizant\\Desktop\\Java-SDET\\Selenium\\Notes\\WebDriver\\37.JSExecutor_FileUpload_ScrollingPage.txt");

        String file1 = "C:\\Users\\2494393\\OneDrive - Cognizant\\Desktop\\Java-SDET\\Selenium\\Notes\\WebDriver\\37.JSExecutor_FileUpload_ScrollingPage.txt";
        String file2 = "C:\\Users\\2494393\\OneDrive - Cognizant\\Desktop\\Java-SDET\\Selenium\\Notes\\WebDriver\\22.SeleniumLocators.txt";

        driver.findElement(By.id("filesToUpload")).sendKeys(file1+"\n"+file2);

    }
}
