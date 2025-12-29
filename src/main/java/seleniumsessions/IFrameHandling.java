package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IFrameHandling {

	public static void main(String[] args) throws InterruptedException {
			
			WebDriver driver = new ChromeDriver();
			
			driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
			
			driver.findElement(By.xpath("//img[@title='Vehicle-Registration-Forms-and-Examples']")).click();
			
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));
			
			driver.findElement(By.xpath("//input[@id='RESULT_TextField-1']")).sendKeys("AutomatedTest");
			driver.findElement(By.cssSelector("#RESULT_TextField-3")).sendKeys("Bangalore");
			driver.findElement(By.cssSelector("#RESULT_TextField-4")).sendKeys("08/03/2025");
			driver.findElement(By.cssSelector("#RESULT_TextArea-5")).sendKeys("iFrameAutomatedTesting");
			driver.findElement(By.cssSelector("#RESULT_FileUpload-6")).sendKeys("C://Users//Haseeb//OneDrive//Desktop//SampleUploadFile.txt");
			driver.findElement(By.cssSelector("#RESULT_TextField-8")).sendKeys("Hamza");
			driver.findElement(By.cssSelector("#RESULT_TextField-9")).sendKeys("Hasan");
			driver.findElement(By.cssSelector("#RESULT_TextField-10")).sendKeys("#1,BangaloreRd");
			driver.findElement(By.cssSelector("#RESULT_TextField-11")).sendKeys("BloreArea");
			driver.findElement(By.cssSelector("#RESULT_TextField-12")).sendKeys("Chicago");
			
			Select select = new Select(driver.findElement(By.xpath("//select[@id='RESULT_RadioButton-13']")));
			select.selectByVisibleText("Illinois");
			
			driver.findElement(By.cssSelector("#RESULT_TextField-14")).sendKeys("67001");
			driver.findElement(By.cssSelector("#RESULT_TextField-15")).sendKeys("6700167001");
			driver.findElement(By.cssSelector("#RESULT_TextField-16")).sendKeys("test123@gmail.com");
			driver.findElement(By.cssSelector("#FSsubmit")).click();
			
			Thread.sleep(5000);
			
			driver.switchTo().defaultContent(); //back to main page
			
			String headerText = driver.findElement(By.cssSelector(".details__form-preview-title")).getText();
			
			System.out.println(headerText);
			
			
	}

}
