package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleLanguageLinks {

static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver= new ChromeDriver();
		driver.get("https://www.google.com/");
		
		List<WebElement> langElements = driver.findElements(By.xpath("//div[@id='SIvCob']/a"));
		
		
		for(WebElement e : langElements) {
			String text= e.getText();
			System.out.println(text);
			String langLinks = e.getAttribute("href");
			System.out.println(langLinks);
			if(text.equals("ಕನ್ನಡ")) {
				e.click();
				break;
			}
		}
		
		
		
		
	}

}
