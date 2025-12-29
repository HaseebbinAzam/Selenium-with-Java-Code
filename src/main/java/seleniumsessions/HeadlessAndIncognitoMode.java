package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HeadlessAndIncognitoMode {

	public static void main(String[] args) {
	
		
		//headless mode: 
		//no browser-- blocking the browser visibility
		//faster then UI browser
		//when to use--> headless bases OS -- linux, docker, VM
		//for simple and small test cases --yes
		//it might not work with complex html element
		//not recommended -- no user experience
		
		
		ChromeOptions co = new ChromeOptions();
		//co.addArguments("--headless");
		co.addArguments("--incognito");
		
		FirefoxOptions fo = new FirefoxOptions();
		fo.addArguments("--headless");
		
		EdgeOptions eo = new EdgeOptions();
		eo.addArguments("--headless");
		
		WebDriver driver = new ChromeDriver(co);
		//WebDriver driver = new FirefoxDriver(fo);
		//WebDriver driver = new EdgeDriver(eo);
		
		
		
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());
		
		//driver.quit();
	}

}
