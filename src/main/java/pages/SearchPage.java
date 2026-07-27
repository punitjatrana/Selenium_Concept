package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class SearchPage {
	
WebDriver driver;
	
	public SearchPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	WebElement searchField;
	
	@FindBy(xpath="//input[@id='nav-search-submit-button']")
	WebElement clickSearch;
	
	@FindBy(xpath="//ul[@id='filter-p_123']//span[text()='Apple']")
	WebElement Brands;
	
    @FindBy(xpath="//li[@id='p_n_g-1003492455111/81332996031']//span[text()='256 GB']") WebElement capacity;
	 
	@FindBy(xpath="//h2[@aria-label='Sponsored Ad - iPhone 17 Pro 256 GB: 15.93 cm (6.3″) Display with Promotion up to 120Hz, A19 Pro Chip, Breakthrough Battery Life, Pro Fusion Camera System with Center Stage Front Camera; Silver']")
	WebElement singleProduct;
	
	@FindBy(xpath="//span[contains(@class,'swatch-title-text-display') and contains(text(),'256')]")
	WebElement memory;
	
	
	
	public void searchBox(String product) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement search = wait.until(
	        ExpectedConditions.elementToBeClickable(searchField)
	    );

	    search.click();  // important
	    search.clear();
	    search.sendKeys(product);
	}
	public void searchProduct() {
		
		System.out.println("searchProduct ");
		 clickSearch.click();
	}
	
	
	public void selectCapacity() {
		Brands.click();
		capacity.click();
		System.out.println("select capacity ");
	}
	
	public void selectProduct() {
	    singleProduct.click();
	    System.out.println("selectproduct ");
	    
	   
	    for (String handle : driver.getWindowHandles()) {
	        driver.switchTo().window(handle);
	    }
	}
	
	public void fetchRam() {
	    
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    
	    wait.until(ExpectedConditions.visibilityOf(memory));
	    
	    String actualMemory = memory.getText().trim();
	    
	    System.out.println("Storage Value: " + actualMemory);

	    Assert.assertTrue(actualMemory.contains("256"), "Memory size  match!");
	}
	
}
