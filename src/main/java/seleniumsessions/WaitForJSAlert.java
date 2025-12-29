package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForJSAlert {

	static WebDriver driver = new ChromeDriver();
	
	public static void main(String[] args) {
		
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
		driver.findElement(jsAlertButton).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		
//		System.out.println(alert.getText());
//		alert.accept();
		
		String text = getAlertText(5);
		System.out.println(text);
		
		By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
		driver.findElement(jsPromptButton).click();
		
		alertSendKeys(5, "This is From Selenium");
		
	}

	public static Alert waitForJSAlert(int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.alertIsPresent());	
	}
	
	public static String getAlertText(int timeOut) {
		Alert alert = waitForJSAlert(timeOut);
		String alertText = alert.getText();
		alert.accept();
		return alertText;
	}
	
	public static void acceptJSAlert(int timeOut) {
		 waitForJSAlert(timeOut).accept();
	}
	
	public static void dismissJSAlert(int timeOut) {
		 waitForJSAlert(timeOut).dismiss();
	}
	
	public static void alertSendKeys(int timeOut, String value) {
		Alert alert = waitForJSAlert(timeOut);
		alert.sendKeys(value);
		alert.accept();
	}
	 
}
