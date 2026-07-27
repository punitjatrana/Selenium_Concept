package Testng_Learning;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class File_upload {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		// how to upload single file
//		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("D:\\down\\Book1.xlsx");
//		
//		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("Book1.xlsx")) {
//			System.out.println("file uploaded");
//		}else {
//			System.out.println("file not uploaded");
//		}
		
		// how to upload multiple file 
		 String file1 = "D:\\down\\Book1.xlsx";
		 String file2 = "D:\\down\\myfile.xlsx";
		 driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		 int noOfFile = driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		 if(noOfFile==2) {
			 System.out.println("file upload");
			 
		 }else {
			 System.out.println("file not upload");
		 }
		 if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("Book1.xlsx") &&
		 driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("myfile.xlsx")){
			 System.out.println("file names matched...");
		 }else {
			 System.out.println("file names not matched...");
		 }
		 
		Thread.sleep(3000);
		driver.quit();

	}

}
