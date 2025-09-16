package notes;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;
import objectRepository.ViewContactPage;

@Listeners(ListenerUtility.class)
public class LACRM_SYS08_NotesManagement_Test extends BaseClass{
@Test(groups="sys")
	public void notesManagement_Test() throws InterruptedException, EncryptedDocumentException, IOException
	{
		HomePage hp = new HomePage(driver);
		wUtil.mouseHover(driver,hp.getAllContactsLink());
		hp.getViewAllContactLink().click();
		String contnmae = excelUtil.readExcelData("Contacts", 5, 0);
		driver.findElement(By.xpath("//a[contains(text(),'"+contnmae+"')]")).click();
		Thread.sleep(2000);
		
		ViewContactPage vp = new ViewContactPage(driver);
		String noteData = excelUtil.readExcelData("Notes", 0, 0);
		vp.getEnterNoteTF().sendKeys(noteData);
		vp.getSaveBtn().click();
		
		WebElement noteMsg = vp.getNoteBodyField();
		String NewNote = noteMsg.getText();
		
		Assert.assertEquals(NewNote.contains(noteData), true,"New Note not added");
		ListenerUtility.test.log(Status.PASS," New Notes added successfully");
		
		 ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", noteMsg);
		 wUtil.mouseHover(driver, noteMsg);
		 vp.getEditBtn().click();
		vp.getEditNoteTF().sendKeys(" edited");
		WebElement saveBtn = vp.getSaveChangesbtn();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveBtn);
		saveBtn.click();
		ListenerUtility.test.log(Status.PASS,"Notes edited successfully");
		//Thread.sleep(5000);
		WebElement noteMsg2 = driver.findElement(By.xpath("//p[.='NewNote added edited']"));
		 ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", noteMsg2);
		 wUtil.mouseHover(driver, noteMsg2);
		WebElement deletebtn2 = vp.getDeleteButton();
		
		try{
			deletebtn2.click();
			
		}catch(ElementNotInteractableException e)
		{
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", deletebtn2);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();",deletebtn2);
		}
		 System.out.println("notes deleted");
		 String delMsg = driver.findElement(By.xpath("//span[contains(text(),'This item has been deleted')]")).getText();
		boolean chechDelete = delMsg.contains("This item has been deleted");
		Assert.assertEquals(chechDelete, true,"Notes not deleted");
		ListenerUtility.test.log(Status.PASS,"Notes deleted successfully");
		 
	}
}
