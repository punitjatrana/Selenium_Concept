package getWindows_Topic;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getwindow {

	public static void main(String args[]) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		Set<String> set = driver.getWindowHandles();
		/*
		 * System.out.println(driver.getTitle()); List<String> windowIds = new
		 * ArrayList(set); String parentWinId = windowIds.get(0); String childWinId =
		 * windowIds.get(1); driver.switchTo().window(childWinId);
		 * System.out.println(driver.getTitle()); driver.quit();
		 */
		
		for(String ids:set) {
			String title = driver.switchTo().window(ids).getTitle();
			System.out.println(title);
			
			if(title.equals("OrangeHRM")) {
				driver.close();
				break;
			}
		}
		
	}
}
