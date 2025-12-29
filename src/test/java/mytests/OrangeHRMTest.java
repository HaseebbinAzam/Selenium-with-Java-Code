package mytests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OrangeHRMTest extends BaseTest {

	
	@Test (description = "checks the title of the page...")
	public void loginPageTitleTest() {
		String title = driver.getTitle();
		System.out.println("page title is :" + title);
		Assert.assertEquals(title, "30-Day Advanced Free Trial | HR Software | HRMS | OrangeHRM", "====title is not matched====");
	}
	
	@Test (description = "checks the url of the page...")
	public void loginPageURLTest() {
		String url = driver.getCurrentUrl();
		System.out.println("page url is: " + url);
		Assert.assertEquals(true, url.contains("orangehrm"),"====url is not matched====");
	}
	
}
