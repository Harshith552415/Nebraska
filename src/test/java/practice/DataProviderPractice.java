package practice;

import java.io.IOException;
import java.util.HashMap;

import org.apache.logging.log4j.util.PropertiesUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import objectRepo.LoginPage;

public class DataProviderPractice {

	// same class data provider is there means only name is enough , different class means we need to use qualified name
	
	@Test(dataProvider = "loginData",dataProviderClass = genericUtility.DataProviderUtility.class)
	public void demo1(HashMap<String, String> h) throws IOException {
		SeleniumUtility sutil = new SeleniumUtility();
		PropertiesUtility putil = new PropertiesUtility();
		WebDriver driver = new ChromeDriver();
		sutil.maxmizeWindow(driver);
		sutil.implicitWait(driver, 15);
		String URL=putil.getDataFromProperties("url");
		sutil.accessApplication(driver, URL);
		LoginPage lp = new LoginPage(driver);
		lp.loginToApplication(h.get("username"), h.get("password"));
	}
	
	
	// getting data from same class
	@Test(dataProvider = "getData")
	public void demo(String UN,String PWD) throws IOException {
		SeleniumUtility sutil = new SeleniumUtility();
		PropertiesUtility putil = new PropertiesUtility();
		WebDriver driver = new ChromeDriver();
		sutil.maxmizeWindow(driver);
		sutil.implicitWait(driver, 15);
		String URL=putil.getDataFromProperties("url");
		sutil.accessApplication(driver, URL);
		LoginPage lp = new LoginPage(driver);
		lp.loginToApplication(UN, PWD);
	}
	
	
	@DataProvider(name="getData")
	public Object[][] data() {
		Object obj[][]= {{"admin","admin"},{"admin123","admin123"},{"admin456","admin456"}};
		// we go for object to store all the types of data's(generalize container)
		return obj;
	}
}
