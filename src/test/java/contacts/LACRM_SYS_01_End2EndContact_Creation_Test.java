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
import objectRepository.TaskPage;
import objectRepository.ViewContactPage;
@Listeners(ListenerUtility.class)
public class LACRM_SYS_01_End2EndContact_Creation_Test extends BaseClass{

	@Test(groups="sys")
	public void end2ndContactCreation() throws EncryptedDocumentException, IOException
	{
		HomePage hp = new HomePage(driver);
		ContactsPage cp = new ContactsPage(driver);
		wUtil.mouseHover(driver, hp.getAddBtn());
		hp.getContactLink().click();
		String contName = excelUtil.readExcelData("Contacts",2, 0)+jUtil.random();
		cp.getContactNameTF().sendKeys(contName);
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(cp.getCreateContBtn()));

		try {
			cp.getCreateContBtn().click();
		} catch (ElementClickInterceptedException e) {
		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createBtn);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createBtn);
		}
		
		String conName = driver.findElement(By.xpath("//h1[@class='GRAY_COLOR_6']")).getText();
		boolean status = conName.contains(contName);
		Assert.assertEquals(status, true,"Contact Not created");
		ListenerUtility.test.log(Status.PASS, "Contact created successfully");
		
		ViewContactPage vp = new ViewContactPage(driver);
		vp.getTaskbtn().click();
		TaskPage tp = new TaskPage(driver);
		String tskName = excelUtil.readExcelData("Task", 1, 0);
		tp.getTaskNameTF().sendKeys(tskName);
		WebElement createTaskBtn = wait.until(ExpectedConditions.elementToBeClickable(tp.getCreateTaskBtn()));
		try {
			tp.getCreateTaskBtn().click();
		} catch (ElementClickInterceptedException e) {
		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createTaskBtn);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createTaskBtn);
		}
	
		String taskname = driver.findElement(By.xpath("//div[@class='TaskTodo_TaskHeader']")).getText();
		boolean taskStatus = taskname.contains(tskName);
		Assert.assertEquals(taskStatus,true,"Task not created");
		ListenerUtility.test.log(Status.PASS,"Task created successfully");
		
		wUtil.mouseHover(driver, vp.getAttachItemDD());
		vp.getSalesLeadBttn().click();
		vp.getCreateSalesLeadBttn().click();

		String pipelineName = driver.findElement(By.xpath("//div[@class='PipelineBadgeStatus MediumBold']")).getText();
		System.out.println(pipelineName);
		boolean pName = pipelineName.contains("Prospect");
		Assert.assertEquals(pName,true,"Pipeline not created");
		ListenerUtility.test.log(Status.PASS,"Pipeline created successfully");
	}
}
