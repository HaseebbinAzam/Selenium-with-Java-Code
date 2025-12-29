package mytests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenCartLoginTest extends BaseTest {
	
	@Test (description = "checks the title of the page...")
	public void loginPageTitleTest() {
		String title = driver.getTitle();
		System.out.println("page title is :" + title);
		Assert.assertEquals(title, "Account Login", "====title is not matched====");	
	}
	
	@Test (description = "checks the url of the page...")
	public void loginPageURLTest() {
		String url = driver.getCurrentUrl();
		System.out.println("page url is: " + url);
		Assert.assertEquals(true, url.contains("route=account/login"),"====url is not matched====");
	}
	
	@Test (description = "checks the logo of the page...")
	public void loginPageLogoTest() {
		boolean flag = driver.findElement(By.xpath("//div[@id='logo']//img[@class='img-responsive']")).isDisplayed();
		Assert.assertEquals(flag, true);
	}
	
	

}
