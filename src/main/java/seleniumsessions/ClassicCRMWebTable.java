package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassicCRMWebTable {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("https://classic.crmpro.com/");
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("apiautomation");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Selenium@12345");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		Thread.sleep(3000);
		
		driver.switchTo().frame("mainpanel");
		
		driver.findElement(By.xpath("//li/a[text()='Contacts']")).click();
		
		Thread.sleep(3000);
		
		//driver.findElement(By.xpath("//a[text()='Josh Butler']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
		//driver.findElement(By.xpath("//a[text()='Josh Butler']/parent::td/following-sibling::td/child::a[@context='company']")).getText();

		clickUserName("Josh Butler");
		String companyNameJosh = getCompanyName("Josh Butler");
		System.out.println("Josh Butler's company name is: " + companyNameJosh );
		
		selectUserswithMultipleSameNames("Joe Root");
	}

	
	public static void clickUserName(String userName) {
		driver.findElement(By.xpath("//a[text()='"+userName+"']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
	}
	
	public static String getCompanyName(String userName) {
		return driver.findElement(By.xpath("//a[text()='"+userName+"']/parent::td/following-sibling::td/child::a[@context='company']")).getText();
	}
	
	public static void selectUserswithMultipleSameNames(String userName) {
		 List<WebElement> elements = driver.findElements(By.xpath("//a[text()='"+userName+"']/parent::td/preceding-sibling::td/input[@type='checkbox']"));
		 		for(WebElement e : elements) {
		 			e.click();
		 			}
		 
	}
	
	
}
