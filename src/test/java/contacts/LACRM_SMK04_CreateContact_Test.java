package contacts;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import objectRepository.ContactsPage;
import objectRepository.HomePage;
@Listeners(ListenerUtility.class)
public class LACRM_SMK04_CreateContact_Test extends BaseClass{

	@Test(groups="smk")
	public void createContactTest() throws EncryptedDocumentException, IOException, InterruptedException
	{
		ContactsPage cp = new ContactsPage(driver);
		HomePage hp = new HomePage(driver);
		wUtil.mouseHover(driver, hp.getAddBtn());
		hp.getContactLink().click();
		String contName = excelUtil.readExcelData("Contacts",3, 0)+jUtil.random();
		cp.getContactNameTF().sendKeys(contName);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(cp.getCreateContBtn()));

		try {
			cp.getCreateContBtn().click();
		} catch (ElementClickInterceptedException e) {
		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createBtn);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createBtn);
		}
		Thread.sleep(2000);
		String conName = driver.findElement(By.xpath("//h1[@class='GRAY_COLOR_6']")).getText();
		boolean status = conName.contains(contName);
		Assert.assertEquals(status, true,"Contact Not created");
		ListenerUtility.test.log(Status.PASS, "Contact created successfully");
		//Reporter.log("Contact created successfully",true);
		System.out.println("======Contact Created=======");
	}
}
