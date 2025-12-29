package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class localTest {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/search?q=macbook+pro&as=on&as-show=on&otracker=AS_Query_OrganicAutoSuggest_6_7_na_na_na&otracker1=AS_Query_OrganicAutoSuggest_6_7_na_na_na&as-pos=6&as-type=RECENT&suggestionId=macbook+pro&requestId=c24f5c3a-4db7-45f5-8abf-e0ea495e3790&as-searchtext=macbook%20pro");
		
		
		
	}

}
