package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableHandling {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("https://selectorshub.com/xpath-practice-page/");
		
		Thread.sleep(3000);
		
		//By checkboxJoeRoot = By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']");
		
		//System.out.println(driver.findElement(checkboxJoeRoot).isDisplayed());
		//driver.findElement(checkboxJoeRoot).click();
		//System.out.println(driver.findElement(checkboxJoeRoot).isSelected());
		
//		selectUserName("Joe.Root");
//		selectUserName("John.Smith");
//		selectUserName("Garry.White"); 
//		selectUserName("Kevin.Mathews");
		
		
		List<WebElement> elements = driver.findElements(By.xpath("//a[text()='Joe.Root']/parent::td/following-sibling::td"));
		
		for(WebElement e : elements) {
			System.out.println(e.getText());  
		}
		
		
	
	}
	
	public static void selectUserName(String userName) {
		driver.findElement(By.xpath("//a[text()='"+userName+"']/ancestor::tr//input[@type='checkbox']")).click();
	}

}
