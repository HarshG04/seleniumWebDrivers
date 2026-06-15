package seleniumWebDrivers.day38;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.io.File;

public class EnableExtensionAtRunTime {
    public static void main(String[] args) {
        EdgeOptions options = new EdgeOptions();
        File selectorsHubCrx = new File("C:\\Users\\2494393\\Downloads\\SelectorsHub-Chrome-Web-Store.crx");
        options.addExtensions(selectorsHubCrx);

        WebDriver driver = new EdgeDriver(options);
        driver.get("https://text-compare.com/");




    }
}
