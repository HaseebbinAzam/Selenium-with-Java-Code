package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsConcept {

		
		static WebDriver driver;
		
		public static void main(String[] args) {
			
			driver = new ChromeDriver();
			driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			
			
			//formula -- create a webelement + perform an action (click, sendKeys, getText,
			
			//1. id: unique attribute (rare cases might be duplicate)
			//driver.findElement(By.id("input-email")).sendKeys("haseeb@gmail.com");
			//driver.findElement(By.id("input-password")).sendKeys("test@123");
			
			
			//2. name: can be duplicate
			//driver.findElement(By.name("email")).sendKeys("haseeb@gmail.com");
			
			//3. class name : can be duplicate
			//driver.findElement(By.className("form-control")).sendKeys("haseeb@gmail.com");
			
			//4. xpath : it is not an HTML attribute. xpath is the address of the element in html DOM
//			driver.findElement(By.xpath("//*[@id=\"input-email\"]")).sendKeys("haseeb@gmail.com");
//			driver.findElement(By.xpath("//*[@id=\"input-password\"]")).sendKeys("test@123");
//			driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input")).click();
				
	
			//5. cssSelector : it is not an attribute
			//css - cascaded style sheet
//			driver.findElement(By.cssSelector("#input-email")).sendKeys("haseeb@gmail.com");
//			driver.findElement(By.cssSelector("#input-password")).sendKeys("test@123");
//			driver.findElement(By.cssSelector("#content > div > div:nth-child(2) > div > form > input")).click();
//			
		
			//6. LinkText : only for links. htmltag <a>
			//driver.findElement(By.linkText("Register")).click();
			
			//7. partialLinkText -- use case - when a paragraph behaves like a link
			//driver.findElement(By.partialLinkText("Conditions")).click();
			
			//8. tagName : HTML tag
//			String header = driver.findElement(By.tagName("h2")).getText();
//			System.out.println(header);
			
			
			
	}

}
