package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GetAttributeList {

	public static void main(String[] args) {
	
		
		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver = brUtil.launchBrowser("edge");
		//brUtil.launchURL("https://naveenautomationlabs.com/opencart/");
		brUtil.launchURL("https://flipkart.com/");
		ElementUtil eleUtil = new ElementUtil(driver);
		
		By images = By.tagName("img");
		List<String> attrValList = eleUtil.getElementAttributeList(images, "src");
		
		System.out.println("No. of Images on " + brUtil.getPageTitle() + " page = "+ eleUtil.getElementsCount(images));

		for(String e:attrValList) {
			System.out.println(e);
		}
		
		
//		By links = By.tagName("a");
//		eleUtil.getElementAttributeList(links, "href");
//		eleUtil.getElementAttributeList(links, "title");
		
//		System.out.println("No. of Links on " + brUtil.getPageTitle() + " page = "+ eleUtil.getElementsCount(links));
//		
		
		
		
	}

}
