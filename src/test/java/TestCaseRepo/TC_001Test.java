package TestCaseRepo;


import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericeUtility.BaseClass;
import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;

@Listeners(GenericeUtility.ListenersImplementation.class)
public class TC_001Test extends BaseClass {

	int i=0;
	@Test(retryAnalyzer=GenericeUtility.RetryAnalyzerImplementation.class,groups= {"Smoke","Sanity"})
	public void LE_001() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep=new LeadsPage(driver);
		lep.clickOnCreateIcon();
		if(i<2)
		{
			i++;
			Assert.fail();
		}
		AssertJUnit.fail();
		String fname=eUtil.getSingleCellDataFromExcel("Leads", 1, 1);
		String lname=eUtil.getSingleCellDataFromExcel("Leads", 1, 2);
		String company=eUtil.getSingleCellDataFromExcel("Leads", 1, 3);
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		cnlp.CreateNewLead(fname, lname, company);
		
	}

}
