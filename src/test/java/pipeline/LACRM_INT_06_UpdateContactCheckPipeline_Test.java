package pipeline;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import objectRepository.ContAndCompPage;
import objectRepository.ContactsPage;
import objectRepository.HomePage;

@Listeners(ListenerUtility.class)
public class LACRM_INT_06_UpdateContactCheckPipeline_Test extends BaseClass {
	@Test(groups="int")
	public void updateContCheckPipeline_Test() throws EncryptedDocumentException, IOException
	{
		ContactsPage cp = new ContactsPage(driver);
		String contname=cp.createContact(driver,7);
		HomePage hp = new HomePage(driver);
		hp.getAllContactsLink().click();
		ContAndCompPage ccp= new ContAndCompPage(driver);
		ccp.getContactSearchTF().sendKeys(contname);
		ccp.getContSearchBtn().click();
		
		driver.findElement(By.linkText(contname)).click();
		WebElement attachItem = ccp.getAttachAnItemDD();
		wUtil.mouseHover(driver, attachItem);
		ccp.getProjectPipeline().click();
		
		WebElement createProj = ccp.getCreateProjectBtn();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createProj);
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createProj);
	    hp.getWorkbkLink().click();
	    String name = driver.findElement(By.xpath("(//span[@class='ContactBadgeName' and text()='"+contname+"'])[2]")).getText();
	    Assert.assertEquals(name.contains(contname), true,"Pipeline not Linked to contact");
	    ListenerUtility.test.log(Status.PASS,"Pipeline Linked to Contact");
	}
}
