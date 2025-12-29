package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementIsDisplayed {
		
		static WebDriver driver;
		
		public static void main(String[] args) {
			
			driver= new ChromeDriver();
			driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			
		
			By emailId = By.id("input-email11");
			By logo = By.className("img-responsive");
			
//			if(doIsDisplayed(emailId)) {
//				System.out.println("PASS");
//			}
//			else {
//				System.out.println("FAIL");
//			}
		
			isElementDisplayed(logo);
			
			//isDisplayed() method only gives true if the element is displayed, else it will five NoSuchElementException,
			//and it doesn't give false 
	}
		
		public static WebElement getElement(By locator) {
			return driver.findElement(locator);
		}
		
		public static boolean isElementDisplayed(By locator) {
			int elementCount = driver.findElements(locator).size();
			if(elementCount==1) {
				System.out.println("Single element with locator= " + locator + " is dispalyed");
				return true;
			}
			else {
				System.out.println("Zero or Multiple elements with locator= " + locator + " is dispalyed");
				return false;
			}
		}
		
		
		public static boolean isElementDisplayed(By locator, int expectedCount) {
			int elementCount = driver.findElements(locator).size();
			if(elementCount==expectedCount) {
				System.out.println("element with locator= " + locator + " is dispalyed with occurrence of: " + elementCount);
				return true;
			}
			else {
				System.out.println("Zero or Multiple elements with locator= " + locator + " is dispalyed with occurrence of: " + elementCount);
				return false;
			}
		}
		
		public static boolean doIsDisplayed(By locator) {
			try {
			boolean flag = getElement(locator).isDisplayed();
			System.out.println("Element with locator= " + locator + " is dispalyed");
			return flag;
			}
			catch(NoSuchElementException e) {
				System.out.println("Element with locator: " + locator + " is NOT displayed" );
				return false;
			}
		}

}

