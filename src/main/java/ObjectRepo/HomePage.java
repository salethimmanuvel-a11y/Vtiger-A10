package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import GenericeUtility.SeleniumUtility;

public class HomePage {
	
	
	@FindBy(xpath ="//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement Leads;
	
	@FindBy(xpath="//a[@href='index.php?module=Accounts&action=index']")
	private WebElement organization;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	
	@FindBy(how=How.XPATH,using="//a[text()='Sign Out']")
	private WebElement signOut;

	
	
	public HomePage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	public WebElement getLeads() {
		return Leads;
	}

	public WebElement getOrganization() {
		return organization;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getSignOut() {
		return signOut;
	}

	public void clickOnLeadsMenu()
	{
		getLeads().click();
	}
	
	public void clickOnOrganizationMenu()
	{
		getOrganization().click();
	}
	
	public void singnOutOperation(WebDriver driver)
	{
		SeleniumUtility sUtil =new SeleniumUtility();
		sUtil.mouseHovering(driver,getAccountsIcon());
		getSignOut().click();
		
	}
	

}
