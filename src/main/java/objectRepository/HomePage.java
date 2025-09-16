package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	@FindBy(xpath="//button[@aria-label='Search']")
	private WebElement searchBt;
	
	@FindBy(xpath="//button[@aria-label='Add']")
	private WebElement addBtn;
	
	@FindBy(xpath="//a[@aria-label='Workspace']")
	private WebElement workbkLink;
	
	@FindBy(xpath="//a[@aria-label='Calendar']")
	private WebElement calendatLink;
	
	@FindBy(xpath="//a[@aria-label='Reports']")
	private WebElement reportLink;
	
	@FindBy(xpath="//a[@aria-label='Settings']")
	private WebElement settingLink;
	
	@FindBy(xpath="//a[@aria-label='Contacts']")
	private WebElement allContactsLink;
	
	@FindBy(xpath="//a[text()='View all contacts']")
	private WebElement viewAllContLink;
	
	@FindBy(xpath="//button[@aria-label='Account settings']")
	private WebElement accountBtn;
	
	@FindBy(xpath="//span[.='Contact']")
	private WebElement contactLink;
	
	@FindBy(xpath="//span[.='Company']")
	private WebElement companyLink;
	
	@FindBy(xpath="//span[.='Task']")
	private WebElement taskLink;
	
	@FindBy(xpath="//span[.='Event']")
	private WebElement eventLink;
	
	@FindBy(xpath="//a[.='View workspace']")
	private WebElement viewWorkSpLink;
	
	@FindBy(xpath="//a[.='View all contacts']")
	private WebElement viewAllContactLink;
	
	@FindBy(xpath="//span[.='Profile and login info']")
	private WebElement profileLoginLink;
	
	@FindBy(xpath="//span[.='Notifications']")
	private WebElement notificationLink;
	
	@FindBy(xpath="//span[.='Users']")
	private WebElement usersLink;
	
	@FindBy(xpath="//span[.='Groups']")
	private WebElement groupsLink;
	
	@FindBy(xpath="//span[.='Pipelines']")
	private WebElement pipelineLink;
	
	@FindBy(xpath="//span[.='Custom fields']")
	private WebElement customFieldLink;
	
	@FindBy(xpath="//span[.='Form builder']")
	private WebElement formBuildrLink;
	
	@FindBy(linkText="Log out")
	private WebElement logoutLink;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getSearchBt() {
		return searchBt;
	}

	public WebElement getAddBtn() {
		return addBtn;
	}

	public WebElement getWorkbkLink() {
		return workbkLink;
	}

	public WebElement getCalendatLink() {
		return calendatLink;
	}

	public WebElement getReportLink() {
		return reportLink;
	}

	public WebElement getSettingLink() {
		return settingLink;
	}

	public WebElement getAccountBtn() {
		return accountBtn;
	}

	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getCompanyLink() {
		return companyLink;
	}

	public WebElement getTaskLink() {
		return taskLink;
	}

	public WebElement getEventLink() {
		return eventLink;
	}

	public WebElement getViewWorkSpLink() {
		return viewWorkSpLink;
	}

	public WebElement getViewAllContactLink() {
		return viewAllContactLink;
	}

	public WebElement getProfileLoginLink() {
		return profileLoginLink;
	}

	public WebElement getNotificationLink() {
		return notificationLink;
	}

	public WebElement getUsersLink() {
		return usersLink;
	}

	public WebElement getGroupsLink() {
		return groupsLink;
	}

	public WebElement getPipelineLink() {
		return pipelineLink;
	}

	public WebElement getCustomFieldLink() {
		return customFieldLink;
	}

	public WebElement getFormBuildrLink() {
		return formBuildrLink;
	}

	public WebElement getLogoutLink() {
		return logoutLink;
	}

	public WebElement getAllContactsLink() {
		return allContactsLink;
	}
	
}
