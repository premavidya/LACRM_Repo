package objectRepository;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewContactPage {
	@FindBy(xpath="(//button[.='Task'])[2]")
	private WebElement taskbtn;
	
	@FindBy(xpath="//button[@class='UnstyledButton NoUnderline TaskTodo_TaskName GRAY_COLOR_6']")
	private WebElement taskMsg;
	
	@FindBy(xpath="//button[.='Create Recruitment Process']")
	private WebElement createRecruitmtBtn;
	
	@FindBy(xpath="//button[text()='Attach an item']")
	private WebElement attachItemDD;
	
	@FindBy(xpath="//button[text()='Sales Lead']")
	private WebElement salesLeadBttn;
	
	@FindBy(xpath="//span[@title='Click to view/edit this Sales Lead']")
	private WebElement SalesMsg;
	
	@FindBy(xpath="//button[text()='Create Sales Lead']")
	private WebElement createSalesLeadBttn;
	
	@FindBy(xpath = "//p[contains(@data-placeholder,'Enter a note about')]")
	private WebElement enterNoteTF;
	
	@FindBy(xpath = "//button[text()='Save note']")
	private WebElement saveBtn;
	
	@FindBy(xpath="//button[.='Save changes']")
	private WebElement saveChangesbtn;
	
	@FindBy (xpath = "//div[@class='ActivityItem_NoteBody']")
	private WebElement noteBodyField;
	
	@FindBy(xpath="//span[.='Edit']")
	private WebElement editBtn;
	
	@FindBy(xpath="//span[@class='ActionLink_Text' and text()='Delete']")
	private WebElement deleteButton;
	
	@FindBy(xpath="//div[@id='RichTextEditor_EditNoteTextField']")
	private WebElement editNoteTF;
	
	public ViewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getCreateSalesLeadBttn() {
		return createSalesLeadBttn;
	}
	public WebElement getTaskbtn() {
		return taskbtn;
	}
	
	public WebElement getEnterNoteTF() {
		return enterNoteTF;
	}
	public WebElement getSaveBtn() {
		return saveBtn;
	}
	public WebElement getNoteBodyField() {
		return noteBodyField;
	}
	public WebElement getEditBtn() {
		return editBtn;
	}
	public WebElement getDeleteButton() {
		return deleteButton;
	}
	public WebElement getEditNoteTF() {
		return editNoteTF;
	}
	public WebElement getSalesLeadBttn() {
		return salesLeadBttn;
	}
	public WebElement getTaskMsg() {
		return taskMsg;
	}
	public WebElement getCreateRecruitmtBtn() {
		return createRecruitmtBtn;
	}
	public WebElement getSalesMsg() {
		return SalesMsg;
	}
	public WebElement getAttachItemDD() {
		return attachItemDD;
	}
	public WebElement getSaveChangesbtn() {
		return saveChangesbtn;
	}
	
	
}
