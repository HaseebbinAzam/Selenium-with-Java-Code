package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMElementHandle {
	
	/*
	 * The #shadow-root element is part of the Shadow DOM, a powerful web component feature that encapsulates HTML, CSS, 
	 * and JavaScript so they don’t interfere with the rest of the page. It’s like a mini DOM inside an element, 
	 * hidden from the main document tree unless explicitly accessed.
	 * 
	 * What is #shadow-root?
- It represents the entry point to a Shadow DOM.
- Shadow DOMs are used in Web Components to encapsulate styles and markup.
- You’ll often see it in browser dev tools like:
<custom-element>
  #shadow-root (open)
    <div class="inside-shadow">Hello</div>
</custom-element>


There are two types:
- Open: Accessible via JavaScript (element.shadowRoot)
- Closed: Not accessible directly (Selenium can't reach it unless the page exposes it)

Why Use Shadow DOM?
- Encapsulation: Styles and scripts inside don’t leak out, and external styles don’t leak in.
- Reusability: Developers can create reusable components without worrying about conflicts.
- Maintainability: Cleaner separation of concerns.
Example: A <date-picker> component might have its own calendar UI, styles, and logic—all hidden inside its shadow DOM.


	 */

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/iframe-in-shadow-dom/");
		
		String jsScript="return document.querySelector(\"#userName\").shadowRoot.querySelector(\"#app2\").shadowRoot.querySelector(\"#pizza\")";
		
		//driver.findElement(By.id("pizza")).sendKeys("Cheeze Pizza");
		
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		WebElement pizza = (WebElement)js.executeScript(jsScript);
		pizza.sendKeys("Cheeze Pizza");
		
		
	}

}
