package seleniumsessions;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowWithMultipleTabsHandling {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/web/index.php/auth/login");
		String parentWindowID = driver.getWindowHandle();
		System.out.println(parentWindowID);
		driver.switchTo().window(parentWindowID);
		System.out.println(driver.getCurrentUrl());
		
		driver.findElement(By.xpath("//a[contains(@href,'x.com')]")).click();
		driver.findElement(By.xpath("//a[contains(@href,'facebook')]")).click();
		driver.findElement(By.xpath("//a[contains(@href,'linkedin.com')]")).click();
		driver.findElement(By.xpath("//a[contains(@href,'youtube')]")).click(); 
		driver.findElement(By.xpath("//a[contains(@href,'instagram')]")).click(); 
		
		Set<String> windowHandles = driver.getWindowHandles();
		Iterator<String> it = windowHandles.iterator();
		List<String> windowsId = new ArrayList<String>();
		
		while(it.hasNext()) {
			String br = it.next();
			//System.out.println(br);
			windowsId.add(br);
			if(br.equals(parentWindowID)) {
				System.out.println("The parent window ID is: " + br);
				System.out.println("The parent URL is: "+ driver.getCurrentUrl());
			}
			else {
				driver.switchTo().window(br);
				Thread.sleep(2000);
				System.out.println(driver.getCurrentUrl());
				driver.close();
			}
		}
		
		System.out.println(windowsId.size());
		System.out.println(windowsId);
		
		driver.switchTo().window(parentWindowID); //as after last close, the driver is/might be lost
		System.out.println(driver.getCurrentUrl());
		
//		driver.switchTo().window(windowsId.get(1));
//		Thread.sleep(2000);
//		System.out.println(driver.getCurrentUrl());
//		driver.close();
//		
//		driver.switchTo().window(windowsId.get(2));
//		Thread.sleep(2000);
//		System.out.println(driver.getCurrentUrl());
//		driver.close();
//		
//		driver.switchTo().window(windowsId.get(3));
//		Thread.sleep(2000);
//		System.out.println(driver.getCurrentUrl());
//		driver.close();
//		
//		driver.switchTo().window(windowsId.get(4));
//		Thread.sleep(2000);
//		System.out.println(driver.getCurrentUrl());
//		driver.close();
//		
//		driver.switchTo().window(windowsId.get(5));
//		Thread.sleep(2000);
//		System.out.println(driver.getCurrentUrl());
//		driver.close();
//		
//		driver.switchTo().window(windowsId.get(0));
//		Thread.sleep(2000);
//		System.out.println(driver.getCurrentUrl());
//		driver.quit();
		
		
		
		
		
	}

}
