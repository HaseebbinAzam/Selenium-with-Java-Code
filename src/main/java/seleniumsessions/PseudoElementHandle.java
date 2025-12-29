package seleniumsessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PseudoElementHandle {

	public static void main(String[] args) {
	
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String firstNameJSContent = "return window.getComputedStyle(document.querySelector(\"label[for='input-firstname']\"),'::before').getPropertyValue('content');";
		String firstNameJSColor = "return window.getComputedStyle(document.querySelector(\"label[for='input-firstname']\"),'::before').getPropertyValue('color');";
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String firstNameMand = js.executeScript(firstNameJSContent).toString();
		
		System.out.println(firstNameMand);
		
		if(firstNameMand.contains("*")) {
			System.out.println("firstName is Mandatory feild");
		}
		
		
		String firstNameColor = js.executeScript(firstNameJSColor).toString();
		System.out.println(firstNameColor);
		
		
	}

}
