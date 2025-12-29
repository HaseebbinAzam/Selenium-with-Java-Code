package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextConcept {
	static WebDriver driver;

	public static void main(String[] args) {
	
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		
		String header = driver.findElement(By.tagName("h2")).getText();
		System.out.println(header);
		
		String forgotLinkText = driver.findElement(By.linkText("Forgotten Password")).getText();
		System.out.println(forgotLinkText);
		
		
		String para = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/div/p[2]")).getText();
		System.out.println(para);
		
		By forgotLink_ele = By.linkText("Forgotten Password");
		System.out.println(doGetText(forgotLink_ele));
		
		
	}

	
	public static String doGetText(By locator) {
		String elementText = getElement(locator).getText();
		return elementText;
	}
	
	public static WebElement getElement(By locator) {
		WebElement element = driver.findElement(locator);
		return element;
	}
	
	
}
