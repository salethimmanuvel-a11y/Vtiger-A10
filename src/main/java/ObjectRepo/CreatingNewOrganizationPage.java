package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewOrganizationPage {
	
	
	@FindBy(name="accountname")
	private WebElement organzationTextField;
	
	@FindBy(name="website")
	private WebElement websiteTextField;
	
	@FindBy(name="employees")
	private WebElement emoplyeesTextField;
	
	@FindBy(name="industry")
	private WebElement industryTextField;
	
	@FindBy(name="phone")
	private WebElement phoneTextField;
	
	@FindBy(name="email1")
	private WebElement emailTextField;
	
	@FindBy(name="ship_city")
	private WebElement ShippingCityTextField;
	
	@FindBy(name="ship_state")
	private WebElement ShippingStateTextField;
	
	@FindBy(name="ship_country")
	private WebElement ShippingCountryTextField;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement savePoint;
	
	public  CreatingNewOrganizationPage(WebDriver driver) {
		
		PageFactory.initElements(driver, null);
	}

	public WebElement getOrganzationTextField() {
		return organzationTextField;
	}

	public WebElement getWebsiteTextField() {
		return websiteTextField;
	}

	public WebElement getEmoplyeesTextField() {
		return emoplyeesTextField;
	}

	public WebElement getIndustryTextField() {
		return industryTextField;
	}

	public WebElement getPhoneTextField() {
		return phoneTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getShippingCityTextField() {
		return ShippingCityTextField;
	}

	public WebElement getShippingStateTextField() {
		return ShippingStateTextField;
	}

	public WebElement getShippingCountryTextField() {
		return ShippingCountryTextField;
	}

	public WebElement getSavePoint() {
		return savePoint;
	}
	
	public void CreatingNewOrganizationPage(String orgName,String website,String employees)
	{
		getOrganzationTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getEmoplyeesTextField().sendKeys(employees);
		getSavePoint().click();
	}
	
	public void CreatingNewOrganizationPage(String orgName,String website,String industry,String phone)
	{
		getOrganzationTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getIndustryTextField().sendKeys(industry);
		getPhoneTextField().sendKeys(phone);
		getSavePoint().click();
	}
	public void CreatingNewOrganizationPage(String orgName,String website,String industry,String phone,String email,String shCity,String shState,String shCountry)
	{
		getOrganzationTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getIndustryTextField().sendKeys(industry);
		getPhoneTextField().sendKeys(phone);
		getEmailTextField().sendKeys(email);
		getShippingCityTextField().sendKeys(shCity);
		getShippingStateTextField().sendKeys(shState);
		getShippingCountryTextField().sendKeys(shCountry);
		getSavePoint().click();
	}
	
	
	
	
	
	
	
	

}
