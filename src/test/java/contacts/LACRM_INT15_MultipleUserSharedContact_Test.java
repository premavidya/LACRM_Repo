package contacts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;


import genericUtility.BaseClass1;
import genericUtility.FileUtility;
import genericUtility.ListenerUtility;
import genericUtility.WebDriverUtility;
import objectRepository.ContactsPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;


@Listeners(ListenerUtility.class)
public class LACRM_INT15_MultipleUserSharedContact_Test extends BaseClass1 {
	@Test(groups="int")
	public void multipleUserSharedContact_Test() throws EncryptedDocumentException, IOException
	{
		ContactsPage cp = new ContactsPage(driver);
		String contname=cp.createContact(driver,6);
		HomePage hp = new HomePage(driver);
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.mouseHover(driver, hp.getAccountBtn());
		hp.getLogoutLink().click();
				
		LoginPage lp = new LoginPage(driver);
		FileUtility futil = new FileUtility();
		lp.getEmailTF().sendKeys(futil.readCommonData("user2"));
		lp.getPasswordTF().sendKeys(futil.readCommonData("password2"));
		lp.getLoginBt().click();
		hp.getSearchBt().click();
		driver.findElement(By.xpath("//input[@id='NavContactSearchBar']")).sendKeys(contname);
		String conNam = driver.findElement(By.xpath("//div[@class='SearchDialogContactName GRAY_COLOR_6']")).getText();
		boolean status = contname.contains(conNam);
		Assert.assertEquals(status,true,"Contact name not found");
		ListenerUtility.test.log(Status.PASS, "Contact name Found");
		
	}
	
}
