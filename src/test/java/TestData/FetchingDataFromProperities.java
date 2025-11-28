package TestData;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingDataFromProperities {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		FileInputStream fils=new FileInputStream("‪C:\\Users\\ADMIN\\Documents");
		Properties prop=new Properties();
		prop.load(fils);
		String url=prop.getProperty("url");
		String un=prop.getProperty("‪username");
		System.out.println(un);
		System.out.println(url);
		
		WebDriver driver=new ChromeDriver();
		driver.get(url);
		Thread.sleep(1000);
		driver.findElement(By.xpath("https://www.instagram.com/")).sendKeys(url);
		

	}

}
