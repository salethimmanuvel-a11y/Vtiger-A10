package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	
	
	@FindBy(xpath="//img[@title='Create Organization...']")
	private WebElement createNewOrganizationIcon;
	
	public  OrganizationPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateNewOrganizationIcon() {
		return createNewOrganizationIcon;
	}
	
	/**
	 * This is a business liabiary to click on create new organization icon
	 */
	
	public void clickOperationIcon() {
		
		getCreateNewOrganizationIcon().click();
	}
	

}
