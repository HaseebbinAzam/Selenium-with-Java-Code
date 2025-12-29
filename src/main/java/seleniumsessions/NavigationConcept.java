package seleniumsessions;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationConcept {

	static WebDriver driver;

	public static void main(String[] args) throws MalformedURLException {
	
		
		driver = new ChromeDriver();
//		driver.get("https://google.com");
//		System.out.println(driver.getTitle());
//		
//		//navigate().to and get() works same -- no difference , 
		//but in to()  it is overloaded to use URL directly
		//to() method internally call get() method only.
//		driver.navigate().to("https://amazon.com");
//		System.out.println(driver.getTitle());
//		
//		driver.navigate().back();
//		System.out.println(driver.getTitle());
//		
//		driver.navigate().forward();
//		System.out.println(driver.getTitle());
//		
//		driver.navigate().back();
//		System.out.println(driver.getTitle());
		
		driver.navigate().to(new URL("https://google.com"));
		
		
	}

}
