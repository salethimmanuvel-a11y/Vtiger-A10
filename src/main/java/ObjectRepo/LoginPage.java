package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	//////********Locating the WebElement******///////
	
	@FindBy(xpath="//input[@name='user_name']")
	private WebElement usernameTextField;
	
	@FindBy(name="user_password")
	private WebElement passwordTextFiled;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;
	
	//////////*********Initilaizing the WebElement********////////
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	//public getter methods

	public WebElement getusernameTextFiled() {
		
		return usernameTextField;
	}
	
	public WebElement getpasswordTextFiled() {
		
		return passwordTextFiled;
	}
	
	public WebElement getLoginBtn() {
		
		return loginBtn;
	}
	
	////////////***********Utilizing the WebElement*********////////////////
	
	/**
	 * This is a business liabiary to perform login operation to the Web application
	 * @param un
	 * @param pwn
	 */
	
	public void loginToApplication(String un, String pwn)
	{
		getusernameTextFiled().sendKeys(un);
		getpasswordTextFiled().sendKeys(pwn);
		getLoginBtn().click();
	}
}
