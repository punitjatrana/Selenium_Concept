package Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BaseClass {

    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static Properties prop;

    public WebDriver getDriver() {
        return driver.get();
    }

    @BeforeTest
    @Parameters("browser")
    public void setup(String br) throws IOException {

        prop = new Properties();
        FileInputStream fis = new FileInputStream(
                "C:\\Users\\Admin\\eclipse-workspace\\maven-demo-project\\src\\test\\resources\\config.properties");
        prop.load(fis);

        if (br.equalsIgnoreCase("chrome")) {
            driver.set(new ChromeDriver());
        } else if (br.equalsIgnoreCase("firefox")) {
            driver.set(new FirefoxDriver());
        } else if (br.equalsIgnoreCase("edge")) {
            driver.set(new EdgeDriver());
        }

        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        getDriver().get(prop.getProperty("url"));
        getDriver().manage().window().maximize();
    }

    @AfterTest
    public void tearDown() {
        getDriver().quit();
        driver.remove();
    }
}