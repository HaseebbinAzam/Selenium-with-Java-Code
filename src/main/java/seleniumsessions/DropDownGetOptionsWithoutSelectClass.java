package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownGetOptionsWithoutSelectClass {

static WebDriver driver;
	
	public static void main(String[] args) {
		
		//Interview Questions
		//1. select a value from drop down without using select class methods : by index, by value, by visibletext
		//2. select a value from drop without using select class
		
		driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/en/contact-sales");

		By country = By.id("Form_getForm_Country");
		By employee = By.id("Form_getForm_NoOfEmployees");
		
		Select select_country = new Select(driver.findElement(country));
		
		select_country.selectByContainsVisibleText("India");
		
		By country_options = By.xpath("//select [@id='Form_getForm_Country']/option");
		
//		List<WebElement> countryList = driver.findElements(country_options);
//		System.out.println(countryList.size());
//		
//		for(WebElement e : countryList) {
//			String text = e.getText();
//			if(text.equals("India")) {
//				e.click();
//				break;
//			}
//			
//		}
		
		
		selectValueFromDropDownwithoutSelectClass("India", country_options);
		
	}

	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static void selectValueFromDropDown(By locator, String OptionText) {
		Select select = new Select(getElement(locator));
		List<WebElement> optionsList = select.getOptions();
		
		for(WebElement e : optionsList ) {
			String text = e.getText();
			if(text.equals(OptionText.trim())) {
				e.click();
				break;
			}
		}
	}
	
	
	public static void selectValueFromDropDownwithoutSelectClass(String OptionText, By locator ) {
		List<WebElement> optionsList = driver.findElements(locator);	
		for(WebElement e : optionsList) {
			String text = e.getText();
			if(text.equals(OptionText)) {
				e.click();
				break;
			}
			
		}
	}
	
}
