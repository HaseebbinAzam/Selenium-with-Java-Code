package seleniumsessions;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowSizeConcept {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//driver.manage().window().maximize();
		
		driver.manage().window().fullscreen();
		
		Thread.sleep(2000);
		//driver.manage().window().minimize();//introduced in selenium 4.x
		
		Dimension dim = new Dimension(500, 700);
		driver.manage().window().setSize(dim);
		
	}

}
