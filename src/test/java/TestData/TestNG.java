package TestData;

import org.testng.annotations.Test;
import org.testng.annotations.Listeners;


@Listeners(GenericeUtility.ListenersImplementation.class)
public class TestNG {
	@Test
	public void createUser()
	{
		System.out.println("User created");
	}
	@Test
	public void modifyUser()
	{
		System.out.println("User modifer");
	}
	@Test
	public void deleteModifer()
	{
		System.out.println("User deleted");
	}
	

}
