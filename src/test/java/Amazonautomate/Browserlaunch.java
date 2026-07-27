package Amazonautomate;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Browserlaunch {

    public static WebDriver driver;
    public static Properties prop;

    public void setup() throws IOException {
    	prop = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\eclipse-workspace\\maven-demo-project\\src\\test\\resources\\config.properties");
        prop.load(fis);

        String browser = prop.getProperty("browser");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.com/");   

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
    }

    public void tearDown() {
        driver.quit();
    }
}