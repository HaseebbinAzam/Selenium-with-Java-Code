package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SVGElementHandling {
	
	/*
	 *  SVG elements behave differently in XPath because they belong to a different XML namespace than regular HTML elements. 
	 *  Here's a breakdown of why we use expressions like //*[name()='svg'] or //*[local-name()='svg'] instead of the usual //svg.

🧬 Why SVG Needs Special XPath Treatment
SVG elements are part of the SVG namespace, not the default XHTML namespace used by most HTML elements. XPath engines (especially in browsers and Selenium) treat these namespaces distinctly.
🔍 What Happens with Regular XPath?
//svg


This assumes the element is in the default namespace. But since <svg> belongs to the SVG namespace, this query often fails to match anything unless the XPath engine is namespace-aware and properly configured.

✅ Correct XPath for SVG Elements
To bypass namespace issues, we use:
//*[local-name()='svg']


or
//*[name()='svg']


These expressions:
- Ignore the namespace and match based on the tag's local name.
- Work reliably across browsers and tools like Selenium, Playwright, etc.

| Function | What It Returns | Includes Namespace Prefix? | 
| name() | Full name of the node (with prefix, if any) | ✅ Yes | 
| local-name() | Just the local part of the name | ❌ No | 

Given this XML:
<x:svg xmlns:x="http://www.w3.org/2000/svg">
  <x:circle />
</x:svg>


- name() on <circle> returns: x:circle
- local-name() on <circle> returns: circle

🧪 Why This Matters in Practice
In HTML+SVG documents (like those in browsers):
- SVG elements are in a different namespace.
- XPath engines often don’t resolve namespaces automatically, especially in Selenium or browser automation.
So:
//*[local-name()='circle']


is more reliable than:
//*[name()='circle']

because it ignores the namespace prefix.

⚠️ Gotcha
If the element has no prefix (e.g., <circle> without x:), then name() and local-name() may return the same string. But relying on that is risky in mixed-namespace documents.

	 */

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver(); 
//		driver.get("https://www.flipkart.com/");
//		String svgSearhText = driver.findElement(By.xpath("(//*[local-name()='svg'])[1]")).getText();
//		System.out.println(svgSearhText);
//		
		//driver.get("chrome://settings/");
		//here also there is search icon but that is not an svg element, so can't use above kind of xpath for it.
		
		
		driver.get("https://petdiseasealerts.org/forecast-map/#/");
		
		Thread.sleep(7000);
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'map-instance')]")));
		
		String xpathxpression= "//*[local-name()='svg' and @id='map-svg']/*[name()='g' and @id='features'] /*[name()='g' and @id='regions']//*[name()='path']";
		//valid xpath- //*[local-name()='svg' and @id='map-svg']//*[name()='path']
		
		List<WebElement> stateList = driver.findElements(By.xpath(xpathxpression));
		System.out.println(stateList.size());
		
		//List<String> stateNamesList = new ArrayList<String>();
		for(WebElement e : stateList) {
			String stateNames = e.getAttribute("name");
			System.out.println(stateNames);
			//stateNamesList.add(stateNames);
		}
		
			//System.out.println(stateNamesList);
		
	}

}
