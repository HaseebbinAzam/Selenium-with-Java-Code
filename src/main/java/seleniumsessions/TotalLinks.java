package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TotalLinks {

public static void main(String[] args) {
		
		
		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver = brUtil.launchBrowser("edge");
		//brUtil.launchURL("https://naveenautomationlabs.com/opencart/");
		brUtil.launchURL("https://flipkart.com/");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		
		List<WebElement> linkslist = driver.findElements(By.tagName("a"));
		
		System.out.println("total links = " +linkslist.size());
		
//		int textCounts = 0;
//		int blankTxtCounts =0;
//		for(int i=0; i<linkslist.size(); i++) {
//			String linksText = linkslist.get(i).getText();
//			if(linksText.length()!=0) {
//				System.out.println(linksText);
//				textCounts += 1;
//			}
//			else {
//				blankTxtCounts += 1;
//			}
//			
//		}
//		
//		System.out.println("No of links with text = " +textCounts );
//		System.out.println("No of links without text = " +blankTxtCounts );
//		if((textCounts+blankTxtCounts)==linkslist.size()) {
//			System.out.println("Blank counts & text counts are correct");
//		}
//		else {
//			System.out.println("Counts are incorrect");
//		}
		
//		System.out.println("---------------");
//		
//		
//		int textCountsFE = 0;
//		int blankTxtCountsFE =0;
//		for(WebElement e:linkslist ) {
//			String linksText = e.getText();
//			if(linksText.length()!=0) {
//				System.out.println(linksText);
//				textCountsFE += 1;
//			}
//			else {
//				blankTxtCountsFE += 1;
//			}
//		}
//		
//		System.out.println("No of links with text = " +textCountsFE );
//		System.out.println("No of links without text = " +blankTxtCountsFE );
//		if((textCountsFE+blankTxtCountsFE)==linkslist.size()) {
//			System.out.println("Blank counts & text counts are correct");
//		}
//		else {
//			System.out.println("Counts are incorrect");
//		}
//		
		
		By links = By.tagName("a");
		By images = By.tagName("img");
		
		System.out.println("No. of Images on " + brUtil.getPageTitle() + " page = "+ eleUtil.getElementsCount(images));

		List<String> elementsText = eleUtil.getElementsTextsList(links);
		
		System.out.println(elementsText);
		
		for(String e:elementsText) {
			System.out.println(e);
		}
		
	}


}
