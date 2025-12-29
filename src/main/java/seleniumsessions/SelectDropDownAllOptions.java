package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownAllOptions {

static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/en/contact-sales");

		By country = By.id("Form_getForm_Country");
		By employee = By.id("Form_getForm_NoOfEmployees");
		
		
//		Select select_country = new Select(driver.findElement(country));
//		List<WebElement> country_options = select_country.getOptions();
//		System.out.println(country_options.size());
//		
//		
//		for(WebElement e : country_options) {
//			String text = e.getText();
//			if(text.equals("Country")) {
//				
//			}
//			else {
//				System.out.println(text);
//			}
//			
//		}
		
		System.out.println("--------------");
		getDropDownOptionsTextList(country);
		
		List<String> employee_dropDownList = getDropDownOptionsTextList(employee);
		
//		for(String e: employee_dropDownList) {
//			System.out.println(e);
//		}
		
		
		
		System.out.println(getDropDownOptionsCount(employee));
		System.out.println(getDropDownOptionsCount(country));
		
	}
	
	  
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static List<String> getDropDownOptionsTextList(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> optionsList = select.getOptions();
		List<String> optionsTextList = new ArrayList<String>();
		for(WebElement e : optionsList) {
			String text = e.getText();
			System.out.println(text);
			optionsTextList.add(text);
		}
		return optionsTextList;
		
		
	}
	
	
	public static int getDropDownOptionsCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
	}

}
