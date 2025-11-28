package TestData;

import java.beans.Transient;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class ObitoUchica {
	
	
	@Transient
	public void StrictLevelSoftAssertion() {
		
		String expectedValue="NineTalles";
		String actualValue="Talles";
		System.out.println("Strict Level Soft Assertion Start");
		SoftAssert s=new SoftAssert();
		s.assertEquals(expectedValue, actualValue);
	    s.assertAll();
	    System.out.println("Strict Level Soft Assertion Ends");
	}
	
	public void PartialLevelSoftAssertion() {
		
		String expectedValue="HiddenLeafe";
		String actualValue="Hidden";
		System.out.println("Contins Level Soft Assertion Start");
		SoftAssert s=new SoftAssert();
		s.assertEquals(actualValue, expectedValue);
		s.assertAll();
		System.out.println("Contins Level Soft Assertion Ends");
	}

}
