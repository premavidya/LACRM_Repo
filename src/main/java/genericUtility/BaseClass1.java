package genericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import objectRepository.LoginPage;
import objectRepository.WelcomePage;

public class BaseClass1 {
	public static WebDriver driver;
	public FileUtility fUtil = new FileUtility();
	 
	@BeforeClass
	public void launchBrowse() throws IOException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(fUtil.readCommonData("url"));
	}
	@BeforeMethod
	public void login() throws IOException
	{
		WelcomePage wp = new WelcomePage(driver);
		wp.getLoginBtn().click();
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp();
	}
}
