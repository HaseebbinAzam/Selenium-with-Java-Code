package testngsessions;

import org.testng.annotations.Test;

public class PriorityConcept {
	
	
	@Test (priority = 2, description = "search test")
	public void searchTest() {
		System.out.println("search test");
	}
	
	
	@Test (priority = -3)
	public void addToCartTest() {
		System.out.println("add to cart test");
	}

	
	
	@Test (priority = 1)
	public void checkOutTest() {
		System.out.println("checkOutTest");
	}

	
	@Test 
	public void paymentTest() {
		System.out.println("paymentTest");
	}

	
	@Test (priority = 4)
	public void orderTest() {
		System.out.println("orderTest");
	}


}
