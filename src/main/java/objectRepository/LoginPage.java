package objectRepository;



import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.FileUtility;

public class LoginPage {

	@FindBy(id="Email")
	private WebElement emailTF;
	
	@FindBy(id="Password")
	private WebElement passwordTF;
	
	@FindBy(id="Login")
	private WebElement loginBt;
	
	@FindBy(linkText="Reset your password")
	private WebElement resetPass;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	public void loginToApp() throws IOException
	{
		FileUtility f = new FileUtility();
		
		emailTF.sendKeys(f.readCommonData("username"));
		
		passwordTF.sendKeys(f.readCommonData("password"));
		loginBt.click();
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getPasswordTF() {
		return passwordTF;
	}

	public WebElement getLoginBt() {
		return loginBt;
	}

	public WebElement getResetPass() {
		return resetPass;
	}
	
	
}
