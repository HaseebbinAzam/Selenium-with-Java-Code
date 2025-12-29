package seleniumsessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowHandling {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/web/index.php/auth/login");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(@href,'x.com')]")).click();
		
		Set<String>windowHandles = driver.getWindowHandles();
		
		Iterator<String> it = windowHandles.iterator();
		String parentWindowId = it.next();
		
		System.out.println("parentWindowID is: " + parentWindowId);
		
		String childWindowId = it.next();
		System.out.println("childWindowID is: " + childWindowId);
		
		driver.switchTo().window(childWindowId);
		System.out.println(driver.getCurrentUrl());
		driver.close();//closes only child window
		
		driver.switchTo().window(parentWindowId);
		System.out.println(driver.getCurrentUrl());
		driver.quit(); //closes parent window
		
	}

}
