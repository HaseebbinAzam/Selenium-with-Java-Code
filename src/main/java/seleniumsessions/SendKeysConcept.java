package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysConcept {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//driver.findElement(By.id("input-email")).sendKeys("haseeb@gmail.com");

		//sendKeys is taking a CharSequence... array type (with 3 dot parameters), it is an interface
		//String, StringBuilder & StringBuffer are child of CharSequence Interface
		String name = "Haseeb";
		String role = "SDET";
		StringBuilder sb = new StringBuilder("Automation");
		StringBuffer sf = new StringBuffer("Testing");
		
		//use case -- for filling address
		driver.findElement(By.id("input-email")).sendKeys(name, " ", role, sb , sf );
		
	
		
		
	}
}
