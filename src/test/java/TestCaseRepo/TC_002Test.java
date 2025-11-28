package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import GenericeUtility.BaseClass;
import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;

public class TC_002Test extends BaseClass {
	
	
	@Test(groups= {"Regression"})
	public void LE_002() throws EncryptedDocumentException, IOException
	{
		
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep=new LeadsPage(driver);
		lep.clickOnCreateIcon();
		String lName=eUtil.getSingleCellDataFromExcel("Leads", 4, 1);
		String company=eUtil.getSingleCellDataFromExcel("Leads", 4, 2);
		String title=eUtil.getSingleCellDataFromExcel("Leads", 4, 3);
		String leadsource=eUtil.getSingleCellDataFromExcel("Leads", 4, 4);
		String moblie=eUtil.getSingleCellDataFromExcel("Leads", 4, 5);
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		cnlp.CreateNewLead(lName, company, title, leadsource, moblie);
	}

}
