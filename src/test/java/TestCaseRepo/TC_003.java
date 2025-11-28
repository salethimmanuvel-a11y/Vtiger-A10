package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import GenericeUtility.BaseClass;
import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;

public class TC_003 extends BaseClass{
	
	@Test(groups= {"Smoke"})
	public void LE_003() throws EncryptedDocumentException, IOException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateIcon();
		String lname=eUtil.getSingleCellDataFromExcel("Leads", 7, 1);
		String company=eUtil.getSingleCellDataFromExcel("Leads", 7, 2);
		String title=eUtil.getSingleCellDataFromExcel("Leads", 7, 3);
		String noOfEmpolyeee=eUtil.getSingleCellDataFromExcel("Leads", 7, 4);
		String mobile=eUtil.getSingleCellDataFromExcel("Leads", 7, 5);
		String city=eUtil.getSingleCellDataFromExcel("Leads", 7, 6);
		String state=eUtil.getSingleCellDataFromExcel("Leads", 7, 7);
		String country=eUtil.getSingleCellDataFromExcel("Leads", 7, 8);
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		cnlp.CreateNewLead(lname, company, title, noOfEmpolyeee, mobile, city, state, country);

	}
	
	@Test
	public void m1()
	{
		System.out.println("Wakeup To Reality");
	}

}
