package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsScrolling {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();	
	
		driver.get("https://www.amazon.co.in/");
		
		Actions act = new Actions(driver);
		
//		act.sendKeys(Keys.END).perform();
//		Thread.sleep(2000);
//		act.sendKeys(Keys.HOME).perform();
		
		
		act.scrollToElement(driver.findElement(By.xpath("//a[text()='Help']")))
			.click(driver.findElement(By.xpath("//a[text()='Help']")))
					.build().perform();
		
		
		
	}

}
