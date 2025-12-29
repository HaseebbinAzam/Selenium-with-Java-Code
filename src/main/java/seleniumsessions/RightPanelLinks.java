package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RightPanelLinks {

static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver= new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		List<WebElement> rightPanelElements = driver.findElements(By.xpath("//div[@class='list-group']/a"));
		
		for(WebElement e : rightPanelElements) {
			String text= e.getText();
			System.out.println(text);
//			if(text.equals("My Account")) {
//				e.click();
//				break;
//			}
		}
		
		
List<WebElement> footerElements = driver.findElements(By.xpath("//div[@class='col-sm-3']//li"));

System.out.println(footerElements.size());;
		for(WebElement e : footerElements) {
			String text= e.getText();
			System.out.println(text);
		
		}
		
		
		
	}

}
