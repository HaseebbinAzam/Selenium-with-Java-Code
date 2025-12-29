package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterAccount {

	public static void main(String[] args) {
		
		
		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver = brUtil.launchBrowser("edge");
		brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String title = brUtil.getPageTitle();
		System.out.println("page title is: " +title);
		if(title.equals("Register Account")) {
			System.out.println("title is correct");
		}
		else {
			System.out.println("title is incorrect");
		}
		
		By firstName = By.id("input-firstname");
		By lastName = By.id("input-lastname");
		By emailId = By.id("input-email");
		By telephone = By.id("input-telephone");
		By password = By.id("input-password");
		By confirmPwd = By.id("input-confirm");
		By newsletterYes = By.xpath("//*[@id=\"content\"]/form/fieldset[3]/div/div/label[1]/input");
		By agreeChkBox = By.name("agree");
		By continueBtn = By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
		
		
		ElementUtil eleUtil = new ElementUtil(driver);
		
		eleUtil.doSendKeys(firstName, "Aafiya");
		eleUtil.doSendKeys(lastName, "Farheen");
		eleUtil.doSendKeys(emailId, "aafiyfarheen@gmail.com");
		eleUtil.doSendKeys(telephone, "9632728518");
		eleUtil.doSendKeys(password, "haseeb@1234");
		eleUtil.doSendKeys(confirmPwd, "haseeb@1234");
		eleUtil.doClick(newsletterYes);
		eleUtil.doClick(agreeChkBox);
		eleUtil.doClick(continueBtn);
		
		title = brUtil.getPageTitle();
		System.out.println("page title is: " +title);
		
				
		brUtil.quitBrowser();
		
		
	}

}
