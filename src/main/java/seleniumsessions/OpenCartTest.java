package seleniumsessions;

import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class OpenCartTest {

	public static void main(String[] args) {
	
		ReadProperty propReader = new ReadProperty();
		Properties prop = propReader.initProp();
		 
		String browser = prop.getProperty("browser");
		
		BrowserUtil brUtil = new BrowserUtil();
		
		WebDriver driver = brUtil.launchBrowser(browser);
		
		brUtil.launchURL(prop.getProperty("url"));
		//brUtil.launchURL("https://flipkart.com/");
		//brUtil.launchURL("flipkart.com/https://");
		
		String actTitle = brUtil.getPageTitle();
		System.out.println("Page title is: " + actTitle);
		
		//validation point/checkpoint
		if(actTitle.equals("Your Store")) {
			System.out.println("title is correct");
		}
		else {
			System.out.println("title is incorrect");
		}
		
		String appURL = brUtil.getPageCurrentUrl();
		System.out.println("Current page URL is : " + appURL);
		
		if(appURL.contains("opencart")) {
			System.out.println("URL is correct");
		}
		else {
			System.out.println("URL is incorrect");
		}
		
		brUtil.quitBrowser();
		
		
		
		
	}

}
