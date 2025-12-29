package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementIsDisabled {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://classic.freecrm.com/register/");
		
		By submitButton = By.id("submitButton");
		By agreeCheckBox = By.name("agreeTerms");
		
		System.out.println(driver.findElement(submitButton).isDisplayed()); //true
		System.out.println(driver.findElement(submitButton).isEnabled()); //false
		
		System.out.println(driver.findElement(agreeCheckBox).isSelected()); //false
		
		driver.findElement(agreeCheckBox).click();
		
		System.out.println(driver.findElement(agreeCheckBox).isSelected()); //true
		
		System.out.println(driver.findElement(submitButton).isDisplayed()); //true
		System.out.println(driver.findElement(submitButton).isEnabled()); //true
		
		
		//diff btwn isDisplayed, isEnabled, isSelected
		
	}

}
