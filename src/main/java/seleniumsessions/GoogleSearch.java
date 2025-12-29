package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class GoogleSearch {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver= new FirefoxDriver();
//		driver.get("https://www.google.com/");
//		driver.findElement(By.name("q")).sendKeys("Haj");
//		
//		Thread.sleep(3000);
//		
//		List<WebElement> suggList = driver.findElements(By.xpath("//ul[@class='G43f7e']//div[@class='wM6W7d']/span"));
//		
//		System.out.println(suggList.size());
//		for(WebElement e : suggList) {
//			String text = e.getText();
//			System.out.println(text);
//			if(text.contains("login")) {
//				e.click();
//				break;
//			}
//		}
		
		
		
//		By searchField = By.name("q");
//		By suggestions = By.xpath("//ul[@class='G43f7e']//div[@class='wM6W7d']/span");
//		
//		String searchKey = "Macbook";
//		
//		List<String> googleSearchList= doSearch(searchField, searchKey, suggestions, "m4");
//		
//		for(String e : googleSearchList) {
//			System.out.println(e);
//		}
		
		driver.get("https://www.flipkart.com/");
		
		By searchField = By.name("q");
		By suggestions = By.xpath("//ul[contains(@class,'_1sFryS')]//div[@class='YGcVZO _2VHNef']");
				//ul[@class='_1sFryS _2x2Mmc']//div[2][@class='YGcVZO _2VHNef']");
			//ul[@class='col-12-12 bbjHWC QDWHTu']//div[@class='x6GwIv _2Ipp17']");
		
		doSearch(searchField, "dryfruits", suggestions, "mix");
	
		System.out.println("done");
		
		
		
	}
	
	
	public static void doSearch(By searchField, String searchKey, By suggestions, String value) throws InterruptedException {
		driver.findElement(searchField).sendKeys(searchKey);
		
		Thread.sleep(5000);
		
		List<WebElement> suggList = driver.findElements(suggestions);
		List<String> suggestionsList = new ArrayList<String>();
		System.out.println(suggList.size());
		
		for(WebElement e : suggList) {
			String text = e.getText();
			System.out.println(text);
			if(text.contains(value)) {
				e.click();
				suggestionsList.add(text);
				break;
			}
		}
		//return suggestionsList;
	}

}






