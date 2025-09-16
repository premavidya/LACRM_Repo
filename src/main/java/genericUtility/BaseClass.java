package genericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.WelcomePage;

public class BaseClass {

	
	public static WebDriver driver;
	public JavaUtility jUtil = new JavaUtility();
	public FileUtility fUtil = new FileUtility();
	public ExcelUtility excelUtil= new ExcelUtility();
	public WebDriverUtility wUtil = new WebDriverUtility();
	public ListenerUtility lUtil = new ListenerUtility();
	
	@BeforeSuite
	public void connectDatabase()
	{
		System.out.println("=====Database Connected======");
	}
	
	@AfterSuite
	public void backup()
	{
		System.out.println("======Database closed======");
		
	}
	
	@BeforeClass
	public void launchBrowse() throws IOException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(fUtil.readCommonData("url"));
	}
	
	@AfterClass
	public void closeBrowser()
	{
		driver.close();
		System.out.println("====close browser====");
	}
	
	@BeforeMethod
	public void login() throws IOException
	{
		WelcomePage wp = new WelcomePage(driver);
		wp.getLoginBtn().click();
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp();
	}
	
	@AfterMethod
	public void logout()
	{
		HomePage hp = new HomePage(driver);
		wUtil.mouseHover(driver, hp.getAccountBtn());
		hp.getLogoutLink().click();
		
		System.out.println("===Logout===");
		
	}
	
}
