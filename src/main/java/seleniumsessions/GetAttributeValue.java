package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeValue {

	static WebDriver driver;

	public static void main(String[] args) {
	
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By forgotPwd = By.linkText("Forgotten Password");
		
		String hrefVal = driver.findElement(forgotPwd).getAttribute("href");
		System.out.println(hrefVal);
		
		//interview question--get the value of the text entered  -- use value attribute
		By emailId = By.id("input-email");
		
		driver.findElement(emailId).sendKeys("haseeb@gmail.com");
		String emailID_value = driver.findElement(emailId).getAttribute("value");
		System.out.println(emailID_value);
		
		System.out.println(doGetAttribute(emailId, "value"));
		
	}
	
	

	
	public static String doGetAttribute(By locator, String attrName) {
		return getElement(locator).getAttribute(attrName);
	}
	
	public static WebElement getElement(By locator) {
		WebElement element = driver.findElement(locator);
		return element;
	}
}
	

