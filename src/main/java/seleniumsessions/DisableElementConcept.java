package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisableElementConcept {

static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		
	 By disabledPasswordField = By.id("pass");
	 
	 driver.findElement(disabledPasswordField).click();//nothing will happen with no exception
	 driver.findElement(disabledPasswordField).sendKeys("pwd123");//ElementNotInteractableException: element not interactable
	 //in case of sendKeys() we get exception ENIE
	 
		
		
		
		
		
		
		
	}

}
