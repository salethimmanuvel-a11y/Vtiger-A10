package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import GenericeUtility.BaseClass;
import ObjectRepo.CreatingNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationPage;

public class TC_005 extends BaseClass{
	
	@Test(groups= {"Regression"})
	public void ORG_002() throws EncryptedDocumentException, IOException, InterruptedException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		OrganizationPage op=new OrganizationPage(driver);
		op.clickOperationIcon();
		String orgName=eUtil.getSingleCellDataFromExcel("Organizations", 4, 1);
		String website=eUtil.getSingleCellDataFromExcel("Organizations", 4, 2);
		String industry=eUtil.getSingleCellDataFromExcel("Organizations", 4, 3);
		String phone=eUtil.getSingleCellDataFromExcel("Organizations", 4, 4);
		int randomNumber = jUtil.generateRandomNumber(2000);
		CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
		cnop.CreatingNewOrganizationPage(orgName+randomNumber, website,industry, phone);
		Thread.sleep(2000);
		


	}
	
	
}

