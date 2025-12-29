package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForFrame {

	static WebDriver driver = new ChromeDriver();
	
	public static void main(String[] args) {
		
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		driver.findElement(By.xpath("//img[@title='Vehicle-Registration-Forms-and-Examples']")).click();
		
		By frameLocator = By.xpath("//iframe[contains(@id,'frame-one')]");
		
		waitForFrame(frameLocator, 10);
		
		driver.findElement(By.xpath("//input[@id='RESULT_TextField-1']")).sendKeys("AutomatedTest");
		driver.findElement(By.cssSelector("#RESULT_TextField-3")).sendKeys("Bangalore");
		driver.findElement(By.cssSelector("#RESULT_TextField-4")).sendKeys("08/03/2025");
		driver.findElement(By.cssSelector("#RESULT_TextArea-5")).sendKeys("iFrameAutomatedTesting");
		
		
		driver.switchTo().defaultContent(); //back to main page
		
		String headerText = driver.findElement(By.cssSelector(".details__form-preview-title")).getText();
		System.out.println(headerText);
	}
	
	/**
	 * An expectation for checking whether the given frame is available to switch to.
	 If the frame is available it switches the given driver to the specified frame.
	 * @param frameLocator
	 * @param timeOut
	 */
	public static void waitForFrame(By frameLocator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));	
	}
	
	public static void waitForFrameByIndex(By frameIndex, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIndex));	
	}
	
	public static void waitForFrameByIDOrName(By frameIDOrName, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIDOrName));	
	}
	
	public static void waitForFrameByWebElement(WebElement frameElement, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));	
	}

}
