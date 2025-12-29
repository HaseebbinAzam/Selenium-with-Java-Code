package testngsessions;

import org.testng.annotations.Test;

public class DependsOnConcept {
	
	@Test
	public void loginTest() {
		System.out.println("login test");
	}
	
	
	@Test(dependsOnMethods = "loginTest")
	public void addToCartTest() {
		System.out.println("addToCart test");
	}

}
