package seleniumsessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSAlertPopUpHandling {

	public static void main(String[] args) throws InterruptedException {
	
		//JavaScript popups:
		//1. alert()
		//2. prompt()
		//3. confirm()
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		//Alert alert =driver.switchTo().alert(); //NoAlertPresentException: no such alert
		
		//1.
//		By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
//		
//		driver.findElement(jsAlertButton).click();
//		
//		Alert alert =driver.switchTo().alert();
//		
//		String alertText = alert.getText();
//		System.out.println(alertText);
//		alert.accept();
//		//alert.dismiss(); //removes the alert (like escape button)
		
		//2.
//		By jsConfirmButton = By.xpath("//button[text()='Click for JS Confirm']");
//		
//		driver.findElement(jsConfirmButton).click();
//		Thread.sleep(3000);
//		Alert alert =driver.switchTo().alert();
//		
//		String alertText = alert.getText();
//		System.out.println(alertText);
//		//alert.accept();
//		alert.dismiss(); //removes the alert (like escape button)
		
		
		//3.
//		By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
//		
//		driver.findElement(jsPromptButton).click();
//		Thread.sleep(3000);
//		Alert alert =driver.switchTo().alert();
//		
//		String alertText = alert.getText();
//		System.out.println(alertText);
//		alert.sendKeys("This is from selenium");
//		alert.accept();
		//alert.dismiss(); //removes the alert (like escape button)
		
		
		
		
	}

}
