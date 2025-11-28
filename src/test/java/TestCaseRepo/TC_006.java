package TestCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import GenericeUtility.BaseClass;
import ObjectRepo.CreatingNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationPage;

public class TC_006 extends BaseClass{
	
	@Test(groups= {"Smoke"})
	public void ORG_003() throws EncryptedDocumentException, IOException, InterruptedException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		OrganizationPage op=new OrganizationPage(driver);
		op.clickOperationIcon();
		String orgName=eUtil.getSingleCellDataFromExcel("Organizations", 7, 1);
		String website=eUtil.getSingleCellDataFromExcel("Organizations", 7, 2);
		String phone=eUtil.getSingleCellDataFromExcel("Organizations", 7, 3);
		String email=eUtil.getSingleCellDataFromExcel("Organizations", 7, 4);
		String shippingCity=eUtil.getSingleCellDataFromExcel("Organizations", 7, 5);
		String shippingState=eUtil.getSingleCellDataFromExcel("Organizations", 7, 6);
		String shippingCountry=eUtil.getSingleCellDataFromExcel("Organizations", 7, 7);
		int randomNumber = jUtil.generateRandomNumber(1000);
		CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
		cnop.CreatingNewOrganizationPage(orgName+randomNumber, website, phone,email,shippingCity,shippingState,shippingCountry, shippingCountry);
		Thread.sleep(2000);



	}
	
	

}
