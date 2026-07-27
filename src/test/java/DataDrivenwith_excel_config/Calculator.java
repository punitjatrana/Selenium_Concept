package DataDrivenwith_excel_config;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Calculator {

	public static void main(String args[]) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();
		String filePath=System.getProperty("user.dir")+"\\testdata\\Book1.xlsx";
		int rows = ExcelUtils.getRowCount(filePath, "sheet1");
		
		for(int i=1;i<=rows;i++) {
			// read data from excel
			String pric=ExcelUtils.getCellData(filePath,"Sheet1", i, 0);
			String rateofinterest=ExcelUtils.getCellData(filePath,"Sheet1", i, 1);
			String per1=ExcelUtils.getCellData(filePath,"Sheet1", i, 2);
			String per2=ExcelUtils.getCellData(filePath,"Sheet1", i, 3);
			String fre=ExcelUtils.getCellData(filePath,"Sheet1", i, 4);
			String exp_mvalue=ExcelUtils.getCellData(filePath,"Sheet1", i, 5);
			
			//pass above data into application
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(pric);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateofinterest);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(per1);
			Select perdrp = new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			perdrp.selectByVisibleText(per2);
			
			Select fredrp = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			fredrp.selectByVisibleText(fre);
			driver.findElement(By.xpath("//div[@class='CTR PT15']//a[1]")).click();
			

			// validation
			String act_value=driver.findElement(By.xpath("//span[@id='resp_matval']")).getText();
			
			if(Double.parseDouble(exp_mvalue)==Double.parseDouble(act_value)) {
				System.out.println("Test Passed");
				ExcelUtils.setCellData(filePath, "Sheet1",i, 7, "Passed");
				
				
			}else {
				System.out.println("Test Failed");
				ExcelUtils.setCellData(filePath,"Sheet1",i, 7,"Failed");
				
			}
			Thread.sleep(3);
			driver.findElement(By.xpath("//div[@class='CTR PT15']//a[2]//img[1]")).click();
			
		}// ending of loop
		driver.quit();
	}
}
