package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyTests {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//List<WebElement> footerElementsWithHeaders = driver.findElements(By.cssSelector("h5, .col-sm-3>.list-unstyled > li >a , p>a[href]"));
		List<WebElement> footerElementsWithHeaders = driver.findElements(By.cssSelector("footer a, h5, footer p"));
		
		for(WebElement e : footerElementsWithHeaders) {
			System.out.println(e.getText());
		}
		
	}

}
