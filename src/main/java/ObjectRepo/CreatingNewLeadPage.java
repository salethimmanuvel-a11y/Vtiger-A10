package ObjectRepo;

import org.openqa.selenium.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewLeadPage {
	
	
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement FirstNameTextfield;
	
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement LastNameTextfield;
	
	@FindBy(xpath="//input[@name='company']")
	private WebElement CompanyNameTextfield;
	
	@FindBy(xpath="//input[@id='designation']")
	private WebElement TitleTextfield;
	
	@FindBy(xpath="//input[@name='noofemployees']")
	private WebElement NoEmployeesTextfield;
	
	@FindBy(xpath="//select[@name='leadsource']")
	private WebElement LeadSourse;

	@FindBy(xpath="//input[@name='mobile']")
	private WebElement MobileTextfield;
	

	@FindBy(xpath="//input[@name='city']")
	private WebElement CityTextfield;
	

	@FindBy(xpath="//input[@name='state']")
	private WebElement StateTextfield;
	
	@FindBy(xpath="//input[@name='country']")
	private WebElement CountryTextfield;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement SaveTextfield;
	

	public CreatingNewLeadPage(WebDriver driver) {
		
		PageFactory.initElements(driver, null);
	}
	
	public WebElement getFirstNameTextfield() {
		return FirstNameTextfield;
	}


	public WebElement getLastNameTextfield() {
		return LastNameTextfield;
	}


	public WebElement getCompanyNameTextfield() {
		return CompanyNameTextfield;
	}


	public WebElement getTitleTextfield() {
		return TitleTextfield;
	}


	public WebElement getNoEmployeesTextfield() {
		return NoEmployeesTextfield;
	}


	public WebElement getLeadSourse() {
		return LeadSourse;
	}


	public WebElement getMobileTextfield() {
		return MobileTextfield;
	}


	public WebElement getCityTextfield() {
		return CityTextfield;
	}


	public WebElement getStateTextfield() {
		return StateTextfield;
	}


	public WebElement getCountryTextfield() {
		return CountryTextfield;
	}


	public WebElement getSaveTextfield() {
		return SaveTextfield;
	}


	public void CreateNewLead(String fName,String lName,String company) {
		
		getFirstNameTextfield().sendKeys(fName);
		getLastNameTextfield().sendKeys(lName);
		getCompanyNameTextfield().sendKeys(company);
		getSaveTextfield().click();
	}
	
	public void CreateNewLead(String lName,String company,String title,String leadsource,String mobile) {
		
	     getLastNameTextfield().sendKeys(lName);
	     getCompanyNameTextfield().sendKeys(company);
	     getTitleTextfield().sendKeys(title);
	     getLeadSourse().sendKeys(leadsource);
	     getMobileTextfield().sendKeys(mobile);
	     getSaveTextfield().click();
	}
	
	public void CreateNewLead(String lName,String company,String title,String noEmployees,String mobile,String city,String state,String country) {
		
		getLastNameTextfield().sendKeys(lName);
		getCompanyNameTextfield().sendKeys(company);
		getTitleTextfield().sendKeys(title);
		getNoEmployeesTextfield().sendKeys(noEmployees);
		getMobileTextfield().sendKeys(mobile);
		getCityTextfield().sendKeys(city);
		getStateTextfield().sendKeys(state);
		getCountryTextfield().sendKeys(country);
		getSaveTextfield().click();
		
		
	}
}
