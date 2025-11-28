package TestData;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	
	@Test
	public void StrictLevelHardAssertion() {
		
		String expectedValue="java";
		String actualValue="java";
		System.out.println("Strict Level Hard Assertion Starts");
		Assert.assertEquals(actualValue, expectedValue);
		System.out.println("Strict Level Hard Assertion End");
		
	}
	
	@Test
	public void PartialLevelHardAssertion() {
		
		String expectedValue="Immanuvel";
		String actualValue="Immanu";
		System.out.println("Contains Level Hard Assertion Starts");
		Assert.assertEquals(actualValue, expectedValue);
		System.out.println("Contians Level Hard Assertion End");
	}

}
