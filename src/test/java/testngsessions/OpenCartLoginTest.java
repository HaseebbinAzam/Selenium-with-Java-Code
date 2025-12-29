package testngsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OpenCartLoginTest {
	
	WebDriver driver;
	
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	}
	
	
	@Test (description = "checks the title of the page...")
	public void loginPageTitleTest() {
		String title = driver.getTitle();
		System.out.println("page title is :" + title);
		Assert.assertEquals(title, "Account Login");
	}
	
	@Test (description = "checks the url of the page...")
	public void loginPageURLTest() {
		String url = driver.getCurrentUrl();
		System.out.println("page url is: " + url);
		Assert.assertEquals(true, url.contains("route=account/login"));
	}
	
	@Test (description = "checks the logo of the page...")
	public void loginPageLogoTest() {
		boolean flag = driver.findElement(By.xpath("//div[@id='logo']//img[@class='img-responsive']")).isDisplayed();
		Assert.assertEquals(flag, true);
	}
	
	@AfterTest
	public void tearDown(){
		driver.quit();
	}

}
