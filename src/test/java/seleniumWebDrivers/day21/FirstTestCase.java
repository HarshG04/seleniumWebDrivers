package seleniumWebDrivers.day21;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
    test case
    1. launch browser(chrome browser)
    2. open url : https://www.youtube.com/
    3. validate title should be "YouTube"
    4. close browser


 */
public class FirstTestCase {
    public static void main(String[] args) {

        // 1. launch chrome browser
        // ChromeDriver driver = new ChromeDriver();
        WebDriver driver = new ChromeDriver();

        // 2. open url : https://www.youtube.com/
        // .get() method will take the url as string and open the url in browser driver
        driver.get("https://www.youtube.com/");

        //3. validate title should be "YouTube"
        String originalTitle = driver.getTitle();
        if(originalTitle.equals("YouTube")) System.out.println("test passed");
        else System.out.println("test failed");

        //4 close browser
//        driver.close();
         driver.quit();
    }
}
