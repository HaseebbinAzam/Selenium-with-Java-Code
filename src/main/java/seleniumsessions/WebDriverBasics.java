package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverBasics {

	public static void main(String[] args) {
		
		//java + selenium code (4.x)
		
		//Open the browser
		//WebDriver driver = new ChromeDriver();
		//WebDriver driver = new EdgeDriver();
		WebDriver driver = new FirefoxDriver();
	
		driver.get("https://www.google.com");
		
		String title = driver.getTitle();
		System.out.println("page title is : "+ title);
		
		//validation point/checkpoint
		if(title.equals("Google")) {
			System.out.println("title is correct");
		}
		else {
			System.out.println("title is incorrect");
		}
		
		//Automation steps + validation/checkpoints = Automation Testing
		
		//get the url
		String url = driver.getCurrentUrl();
		System.out.println("current url is : " + url);
		
		//close the browser
		driver.quit();		
		
		
		
		
		
		
		
	}
 
} 
