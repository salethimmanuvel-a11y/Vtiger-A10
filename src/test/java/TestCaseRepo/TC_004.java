package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import GenericeUtility.BaseClass;
import ObjectRepo.CreatingNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;
import ObjectRepo.OrganizationPage;


public class TC_004 extends BaseClass {
	
	
	@Test(groups= {"Regression","Sanity"})
	public void ORG_001() throws EncryptedDocumentException, IOException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnOrganizationMenu();
		OrganizationPage op=new OrganizationPage(driver);
		op.getCreateNewOrganizationIcon();
		String orgname=eUtil.getSingleCellDataFromExcel("Organizations", 1, 1);
		String website=eUtil.getSingleCellDataFromExcel("Organizations", 1, 2);
		String   empooyees=eUtil.getSingleCellDataFromExcel("Organizations", 1, 3);
		CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
		cnop.CreatingNewOrganizationPage(orgname, website, empooyees);
		
	}

}
