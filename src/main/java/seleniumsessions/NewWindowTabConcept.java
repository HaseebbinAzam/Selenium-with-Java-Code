package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowTabConcept {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/web/index.php/auth/login");
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://google.com");
		Thread.sleep(2000);
		driver.getTitle();
		
		System.out.println("Inshallah Afifa & Haseeb with their parents are going to Haj ");

		
	}

}
