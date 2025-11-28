package TestData;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	
	@Test
	public void StrictLevelSoftAssertion() {
		
		String expectedValue="Selenium";
		String actualValue="Selenium";
		System.out.println("Strict Level Soft Assertion Start");
		SoftAssert a=new SoftAssert();
		a.assertEquals(actualValue, expectedValue);
		a.assertAll();
		System.out.println("Strict Level Soft Assertion End");
		
	}
	
	@Test
	public void ContainsLevelSoftAssertion() {
		String expectedValue="don";
		String actualValue="London";
		System.out.println("Contains Level Soft Assertion Start");
		SoftAssert a=new SoftAssert();
		a.assertEquals(actualValue, expectedValue);
		a.assertAll();
		System.out.println("Contains Level Soft Assertion End");
	}

}
