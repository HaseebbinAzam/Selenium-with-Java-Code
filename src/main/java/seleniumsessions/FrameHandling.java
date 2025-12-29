package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");
		
		
		//driver.switchTo().frame(2); -- not recommended as index is risky
		//driver.switchTo().frame("main");
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='top.html']")));
		String headerText = driver.findElement(By.tagName("h2")).getText();
		System.out.println(headerText);
		
		//List<WebElement> allFrameElements = driver.findElements(By.xpath("//frame[@src]"));
		//List<WebElement> allFrameElements = driver.findElements(By.tagName("frame"));
		List<WebElement> allFrameElements = driver.findElements(By.xpath("//*[local-name()='frame']"));
		System.out.println("Total frames found: " + allFrameElements.size());

		
		for(WebElement e : allFrameElements) {
			driver.switchTo().frame(e);
			System.out.println(e.getAttribute("name"));
			driver.switchTo().defaultContent();
		}
		
		
		
		
	}

}
