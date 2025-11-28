package GenericeUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import ObjectRepo.HomePage;
import ObjectRepo.LoginPage;

public class BaseClass {
	
	public SeleniumUtility sUtil=new SeleniumUtility();
	public PropertiesUtility pUtil=new PropertiesUtility();
	public ExcelUtility eUtil=new ExcelUtility();
	public JavaUtility jUtil=new JavaUtility();
	public WebDriver driver;
	public static WebDriver sDriver;
	
	@BeforeSuite
	public void createDBConnection()
	{
		System.out.println("DB connection created");
	}
	
	@Parameters("browser")
	@BeforeClass
	public void browserLanch(@Optional("chrome")String BROWSER) throws IOException
	{
		if(BROWSER.equals("chrome"))
			driver =new ChromeDriver();
		else if(BROWSER.equals("edge"))
		{
			System.setProperty("webdriver", ".\\src\\main\\resources\\Driver\\msedgedriver.exe");
			driver =new EdgeDriver();
		}
		else if(BROWSER.equals("firefox"))
			driver =new FirefoxDriver();
		else
			driver =new ChromeDriver();
		sDriver=driver;
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 20);
		String URL=pUtil.getDataFromProperties("url");
		sUtil.accessApplication(driver, URL);
		System.out.println("Broswer Lanched successfully");
	
	}
	@BeforeMethod
	public void loginOperation() throws IOException {
		
		String UN=pUtil.getDataFromProperties("username");
		String PWD=pUtil.getDataFromProperties("password");
		LoginPage lp=new LoginPage(driver);
		lp.loginToApplication(UN, PWD);
		System.out.println("Login done successfully");
	}
	@AfterMethod
	public void logoutOperation()
	{
	
		HomePage hp=new HomePage(driver);
		hp.singnOutOperation(driver);
		System.out.println("Logut done successfully");
		
	}
	@AfterClass
	public void closeBrowser()
	{
		sUtil.closeBrowser(driver);
		System.out.println("Logut done successfilly");
	}
	@AfterClass
	public void closeDBConnection()
	{
		System.out.println("DB connection closed");
	}

}
