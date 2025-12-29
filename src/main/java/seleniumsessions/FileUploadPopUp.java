package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopUp {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://ps.uci.edu/~franklin/doc/file_upload.html");
		//type=file : works for windows/mac/linux
		driver.findElement(By.name("userfile")).sendKeys("C://Users//Haseeb//OneDrive//Desktop//SampleUploadFile.txt");
		
		//if type=file not there then:
		//1. AutoIT - tool : only for windows -- not recommended
		//2. Sikuli - lib : images --need images of each path/folder location as an input 
		//3. Robot class : a Java class supported only for windows machine
		
		
	}

}
