package objectRepository;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.Status;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.ListenerUtility;
import genericUtility.WebDriverUtility;

public class ContactsPage {

	
	@FindBy(xpath="//input[@name='Contact_04pUcp2Vg1mxgah5_4052276781776823130367455837928']")
	private WebElement contactNameTF;
	
	@FindBy(xpath="//button[.='Create contact']")
	private WebElement createContBtn;
	
	@FindBy(id="4053074267579694974371331785615")
	private WebElement emailTF;
	
	@FindBy(id="//input[@id='4053074267697292967841231369148']")
	private WebElement companyTF;
	
	@FindBy(xpath="//span[.='Note']")
	private WebElement addNoteBtn;
	
	@FindBy(xpath="//span[.='Task']")
	private WebElement addTaskBtn;
	
	@FindBy(xpath="//span[.='Sales Lead']")
	private WebElement saleLeadBtn;
	
	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public String createContact(WebDriver driver,int rowNum) throws EncryptedDocumentException, IOException
	{
		ContactsPage cp = new ContactsPage(driver);
		HomePage hp = new HomePage(driver);
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.mouseHover(driver, hp.getAddBtn());
		hp.getContactLink().click();
		ExcelUtility excelUtil = new ExcelUtility();
		JavaUtility jUtil = new JavaUtility();
		String contName = excelUtil.readExcelData("Contacts",rowNum, 0)+jUtil.random();
		cp.getContactNameTF().sendKeys(contName);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(cp.getCreateContBtn()));

		try {
			cp.getCreateContBtn().click();
		} catch (ElementClickInterceptedException e) {
		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createBtn);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createBtn);
		}
		//Thread.sleep(2000);
		String conName = driver.findElement(By.xpath("//h1[@class='GRAY_COLOR_6']")).getText();
		boolean status = conName.contains(contName);
		Assert.assertEquals(status, true,"Contact Not created");
		ListenerUtility.test.log(Status.PASS, "Contact created successfully");
		//Reporter.log("Contact created successfully",true);
		System.out.println("======Contact Created=======");
		return conName;
	}

	public WebElement getContactNameTF() {
		return contactNameTF;
	}

	public WebElement getCreateContBtn() {
		return createContBtn;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getCompanyTF() {
		return companyTF;
	}

	public WebElement getAddNoteBtn() {
		return addNoteBtn;
	}

	public WebElement getAddTaskBtn() {
		return addTaskBtn;
	}

	public WebElement getSaleLeadBtn() {
		return saleLeadBtn;
	}
	
	
}
