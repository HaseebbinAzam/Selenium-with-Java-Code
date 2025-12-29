package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SessionIdWithQuitClose {

	public static void main(String[] args) {
	
		//WebDriver driver = new ChromeDriver();
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://www.google.com");
		
		String title = driver.getTitle();
		System.out.println("page title is : "+ title);
		
		if(title.equals("Google")) {
			System.out.println("title is correct");
		}
		else {
			System.out.println("title is incorrect");
		}
		
		//get the url
		String url = driver.getCurrentUrl();
		System.out.println("current url is : " + url);
		
		//close the browser
		driver.close();
		
		//System.out.println(driver.getTitle());//Session ID is null. Using WebDriver after calling quit()?
		
		
	}

}
