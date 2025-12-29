package seleniumsessions;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * Used for finding elements by their location on a page, rather than their position on the DOM.
 * Elements are returned ordered by their proximity to the last anchor element used for finding
 * them.
 * introduced in selenium 4x
 * CLOSE_IN_PIXELS = 50; near element
 * 
 */

//            above
//             |
//             |
////left<---WebElement ---> right
//             |
//             |
//   near	below

public class RelativeLocatorsConcept {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://www.aqi.in/dashboard/canada");
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(5000);
		
		WebElement baseElement = driver.findElement(By.xpath("//a[text()='Joe.Root']"));
		
		driver.findElement(with(By.tagName("input")).toLeftOf(baseElement)).click();
		
		String Righttext = driver.findElement(with(By.tagName("td")).toRightOf(baseElement)).getText();
		System.out.println(Righttext);
		
		String aboveText= driver.findElement(with(By.tagName("a")).above(baseElement)).getText();
		System.out.println(aboveText);
		
		String belowText= driver.findElement(with(By.tagName("a")).below(baseElement)).getText();
		System.out.println(belowText);
		
		String nearText = driver.findElement(with(By.tagName("td")).near(baseElement)).getText();
		System.out.println(nearText);
		
		WebElement header = driver.findElement(By.xpath("//h2[text()='New Customer']"));
		WebElement continueBtn = driver.findElement(By.linkText("Continue"));
		
		List<WebElement> paraList = driver.findElements(with(By.tagName("p")).below(header).above(continueBtn));
	
		for(WebElement e : paraList) {
			System.out.println(e.getText());
		}
		
		
	}

}
