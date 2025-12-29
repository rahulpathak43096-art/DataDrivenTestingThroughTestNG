package DataDriven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class DataDrivenTestingUsingTestNG {
	public WebDriver driver;
	@Test(dataProvider="EasyCalculation")
	public void Browser(String UserName, String Password) throws Exception {
		driver = Helper.startBrowser("chrome");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturesscreenshot(driver, "Step1. Login To EasyCalculation Application");
		
		driver.findElement(By.id("log_email")).sendKeys("97404673180");
		driver.findElement(By.id("log_password")).sendKeys("raghuBN@123");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusability.capturesscreenshot(driver, "Step2. Logout of the  Application");
	}
	@DataProvider(name="EasyCalculation")
	public Object[][] passData(){
		Object[][] data =new Object[3][2];
		data[0][0]="8076995880";
		data[0][1]="GautamPk";
		
		data[1][0]="8076995880";
		data[1][1]="Gautam@234";
		
		data[2][0]="Gautamzxz";
		data[2][1]="GautamPk";
		
		
		return data;
		
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
