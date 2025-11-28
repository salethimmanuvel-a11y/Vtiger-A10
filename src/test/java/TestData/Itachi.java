package TestData;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Itachi {
	
	
	@Test
	public void StrictLevelHardAssertion() {
		
		String expectedValue="ItachiUchica";
		String actualValue="Itachi";
		System.out.println("Strict Level Hard Assertion Start");
		Assert.assertEquals(expectedValue, actualValue);
		System.out.println("Strict Level Hard Assertion Ends");
	}
	public void PartialLevelHardAssertion() {
		
		String expectedValue="MinatoNamicasin";
		String actualValue="Minato";
		System.out.println("Cotains Level Hard Assertion Starts");
		Assert.assertEquals(actualValue, expectedValue);
		System.out.println("Cotains Level Hard Assertion Ends");
	}

}
