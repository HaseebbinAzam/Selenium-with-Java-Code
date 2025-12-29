package seleniumsessions;

public class TopCastingOptions {

	public static void main(String[] args) {
		
		//1. valid and recommended  --- local execution
		//WebDriver driver = new ChromeDriver();
		
		//2.valid but not recommended
		//SearchContext driver = new ChromeDriver();
		
		//3. valid and recommended 
		//RemoteWebDriver driver = new ChromeDriver();
		
		//4.valid and recommended --- for remote execution with GRID (on AWS,Cloud, Server, VM)
		//WebDriver driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		//5..valid but not recommended
		//SearchContext driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		
		//6. valid and not recommended (since only 2 browsers can be top casted with it, edge & chrome)
		//ChromiumDriver driver = new ChromeDriver();
		
		//7. NOT valid ChromiumDriver is protected
		//RemoteWebDriver driver = new ChromiumDriver
		
				
				
		
		
	}

}
