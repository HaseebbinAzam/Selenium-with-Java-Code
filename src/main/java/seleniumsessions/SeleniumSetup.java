package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumSetup { //for selenium version <4.6.0  (change it in pom.xml file to test this)

	public static void main(String[] args) {
		
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\Haseeb\\OneDrive\\Automation\\seleniumdrivers\\chromedriver.exe");
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		
		
		
		/*
		 * Selenium Manager: >4.6.0+
		 * 1. will check current browser version
		 * 2. will download the respective chromedriver.exe version from the dashboard vendor
		 * 3. will start the server(.exe) ---> NO need to  write System.setProperty()
		 */
		
		//today chrome 132 ---> chromedrive.exe 134
		//tomorrow  134 ---> chromedriver.exe 134 already present, no need to download again
		// it gets downloaded to .cache folder (irrespective of OS)  -- maintain all .exe files (all browsers)
		
		
	}

}
