package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsException {

static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver= new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		
		List<WebElement> rightPanelElements = driver.findElements(By.xpath("//div[@class='list-group']/a111"));
		//Returns:A list of all matching WebElements, or an empty list if nothing matches, No exceptions unlike NSE in findElement method
		
		

	}

}
