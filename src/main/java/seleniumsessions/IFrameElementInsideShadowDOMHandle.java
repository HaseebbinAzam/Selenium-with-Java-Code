package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class IFrameElementInsideShadowDOMHandle {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/iframe-in-shadow-dom/");
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.HOME).perform();
		Thread.sleep(2000);
		
		String script="return document.querySelector(\"#userName\").shadowRoot.querySelector(\"#pact1\")";
		
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		WebElement frameEle = (WebElement)js.executeScript(script);//converting html element into webelement
		
		driver.switchTo().frame(frameEle);
		
		driver.findElement(By.id("glaf")).sendKeys("Mina");
		
		String closeScript = "return document.querySelector(\"#close\")";
		WebElement closeBtn = (WebElement)js.executeScript(closeScript);
		closeBtn.click();
	}

}
