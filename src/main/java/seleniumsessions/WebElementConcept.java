package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {
	/*
	 * From a tester’s perspective, Chrome DevTools is a browser-integrated toolkit that helps you inspect, debug, and validate web applications directly in Google Chrome. It’s like having X-ray vision for the browser—letting you peek under the hood of any webpage to:
- Verify UI elements: Check if buttons, forms, and layouts behave as expected across devices.
- Inspect and manipulate the DOM: Confirm dynamic content rendering and troubleshoot visibility issues.
- Monitor network activity: Track API calls, response codes, and payloads to validate backend communication.
- Debug JavaScript errors: Use the Console and Sources tabs to catch and resolve script failures.
- Test responsiveness: Simulate mobile views and screen sizes to ensure cross-device compatibility.
- Analyze performance: Identify bottlenecks, memory leaks, and rendering delays that affect user experience.
- Validate storage and cookies: Check session data, local storage, and authentication tokens for security and consistency.
In short, DevTools empowers testers to go beyond surface-level testing and investigate root causes of bugs, making it an essential ally for both manual and automation testing workflows.
Want to see how it pairs with Selenium or how to use it to extract XPath for automation? I can walk you through that too!

	 */
	
	static WebDriver driver;

	public static void main(String[] args) {
	
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//chrome dev tools
		
		
		//formula -- create a webelement + perform an action (click, sendKeys, getText,
		
//		//1st approach
//		driver.findElement(By.id("input-email")).sendKeys("haseeb@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("test@123");
//		
//		//2nd approach
//		WebElement emailId =  driver.findElement(By.id("input-email"));
//		WebElement password =  driver.findElement(By.id("input-password"));
//		
//		email.sendKeys("haseeb@gmail.com");
//		password.sendKeys("test@123");
		
		
		
		//3rd approach - By Locator  --- saves locators separately and hence no need to hit server multiple time, server load is less
		
//		By emailId = By.id("input-email");
//		By password= By.id("input-password");
//		
//		WebElement emailId_ele = driver.findElement(emailId);
//		WebElement password_ele = driver.findElement(password);
//		
//		emailId_ele.sendKeys("haseeb@gmail.com");
//		password_ele.sendKeys("test@123");
		
		
		//4th approach -- By locator + generic method for webelements
		
//		By emailId = By.id("input-email");
//		By password= By.id("input-password");
//		
//		getElement(emailId).sendKeys("haseeb@123");
//		getElement(password).sendKeys("test@123"); 
		
		
		//5th approach -- By locator + generic method for webelements and sendKeys
		
//		By emailId = By.id("input-email");
//		By password= By.id("input-password");
//		
//		doSendKeys(emailId, "haseeb@gmail.com");
//		doSendKeys(password, "test@123");
		
		
		//6th approach - -- By locator + generic method for webelements and sendKeys - create generic ElementUtil class
		
		ElementUtil eleUtil = new ElementUtil(driver);
		
		By emailId = By.id("input-email");
		By password= By.id("input-password");
		
		eleUtil.doSendKeys(emailId, "haseeb@gmail.com");
		eleUtil.doSendKeys(password, "test@123");
		
		//7. By locator + BrowserUtil + ElementUtil
		
		}
		
		public static void doSendKeys(By locator, String value) {
			getElement(locator).sendKeys(value);
		}
		

		public static WebElement getElement(By locator) {
			return driver.findElement(locator);
		}

	}