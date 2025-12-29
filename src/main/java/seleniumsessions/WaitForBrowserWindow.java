package seleniumsessions;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForBrowserWindow {

	static WebDriver driver = new ChromeDriver();
	
	public static void main(String[] args) throws InterruptedException {
	
		
		driver.get("https://www.orangehrm.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		By twitter = By.xpath("//a[contains(@href,'x.com')]");
		
		ElementUtil eleutil= new ElementUtil(driver);
		
		eleutil.clickWhenReady(twitter, 10);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		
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

	
	public static boolean waitForWindowsToBe(int totalWindows, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.numberOfWindowsToBe(totalWindows));
		
	}
		
	}


