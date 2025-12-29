package mytests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleTest extends BaseTest {
	
	@Test (description = "checks the title of the page...")
	public void loginPageTitleTest() {
		String title = driver.getTitle();
		System.out.println("page title is :" + title);
		Assert.assertEquals(title, "Google", "====title is not matched====");
	}
	
	@Test (description = "checks the url of the page...")
	public void loginPageURLTest() {
		String url = driver.getCurrentUrl();
		System.out.println("page url is: " + url);
		Assert.assertEquals(true, url.contains("google"),"====url is not matched====");
	}
	

}
