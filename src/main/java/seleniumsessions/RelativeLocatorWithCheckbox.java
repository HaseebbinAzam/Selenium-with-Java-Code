package seleniumsessions;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeLocatorWithCheckbox {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
	
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		WebElement pp = driver.findElement(By.cssSelector("a.agree"));
		
		
		System.out.println(driver.findElement(with(By.tagName("input")).toRightOf(pp)).isDisplayed());
		driver.findElement(with(By.tagName("input")).toRightOf(pp)).click();
		
		
		
		
		
	}

}
