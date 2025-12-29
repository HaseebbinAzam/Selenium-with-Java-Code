package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickConcept {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		
		//right click ---> context click --> context menu
		
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");

		By rightClickEle = By.xpath("//span[text()='right click me']");
		
		Actions act = new Actions(driver);
		act.contextClick(driver.findElement(rightClickEle)).perform();
		
		List<WebElement> contextMenuList = driver.findElements(By.cssSelector("ul.context-menu-list > li.context-menu-icon > span"));
		
		int count= contextMenuList.size();
		System.out.println(count);
		
		List<String> rightTexts= new ArrayList<String>();
		
		for(WebElement ele : contextMenuList) {
			String text = ele.getText();
			System.out.println(text);
			if(text.equals("Quit")) {
				ele.click();
				Alert alert = driver.switchTo().alert();
				String alertText = alert.getText();
				System.out.println(alertText);
				alert.accept();
				break;
			}
			else {
				rightTexts.add(text);
			}
			
		}
		
		System.out.println(rightTexts);
		
		for(String e : rightTexts) {
			act.contextClick(driver.findElement(rightClickEle)).perform();
			for(WebElement elem : contextMenuList) {
				String text1 = elem.getText();
				if(text1.equals(e)) {
				System.out.println(text1);
				elem.click();
				Alert alert1 = driver.switchTo().alert();
				String alertText1 = alert1.getText();
				System.out.println(alertText1);
				alert1.accept();
				break;
				}
			}
		}
		
		
		
		
		
	}

}
