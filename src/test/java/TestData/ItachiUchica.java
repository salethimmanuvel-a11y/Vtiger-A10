package TestData;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ItachiUchica {
	
	@FindBy(xpath="//input[@onkeyup=\"validateUrl('website');\"]")
	private WebElement websiteTextField;
	
	@FindBy(xpath="//input[@id='employees']")
	private WebElement employeesTextField;
	
	@FindBy(xpath="//input[@id='phone']")
	private WebElement phoneTextField;
	
	@FindBy(xpath="//input[@id='email1']")
	private WebElement emailTextField;
	
	@FindBy(xpath="//input[@id='bill_city']")
	private WebElement billingCityTextField;
	
	@FindBy(xpath="//input[@id='bill_state']")
	private WebElement billingStateTextField;
	
	@FindBy(xpath="//input[@id='bill_country']")
	private WebElement billingCountryTextField;
	
	public ItachiUchica(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	public WebElement getWebsiteTextField() {
		return websiteTextField;
	}

	public WebElement getEmployeesTextField() {
		return employeesTextField;
	}

	public WebElement getPhoneTextField() {
		return phoneTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getBillingCityTextField() {
		return billingCityTextField;
	}

	public WebElement getBillingStateTextField() {
		return billingStateTextField;
	}

	public WebElement getBillingCountryTextField() {
		return billingCountryTextField;
	}
	
	public void ItachiUchica(String WebSite,String employees,String phone,String email) {
		
		getWebsiteTextField().sendKeys(WebSite);
		getEmployeesTextField().sendKeys(employees);
		getPhoneTextField().sendKeys(email);
	}
	
	public void ItachiUchica(String WebSite,String employees,String phone,String email,String billingCity) {
		
		getWebsiteTextField().sendKeys(WebSite);
		getEmployeesTextField().sendKeys(employees);
		getPhoneTextField().sendKeys(phone);
		getEmailTextField().sendKeys(email);
		getBillingCityTextField().sendKeys(billingCity);
	}
	
	public void ItachiUchica(String WebSite,String employees,String phone,String email,String billingCity,String state,String country) {
		
		getWebsiteTextField().sendKeys(WebSite);
		getEmployeesTextField().sendKeys(employees);
		getPhoneTextField().sendKeys(email);
		getPhoneTextField().sendKeys(phone);
		getBillingCityTextField().sendKeys(billingCity);
		getBillingStateTextField().sendKeys(state);
		getBillingCountryTextField().sendKeys(country);
	}

}
