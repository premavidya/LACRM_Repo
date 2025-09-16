package pipeline;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;
import objectRepository.PipelinePage;
@Listeners(ListenerUtility.class)
public class LACRM_SMK_06_CreatePipeline_Test extends BaseClass{

	@Test(groups="smk")
	public void createPipeline_Test() throws EncryptedDocumentException, IOException, InterruptedException
	{
		HomePage hp = new HomePage(driver);
		wUtil.mouseHover(driver,hp.getSettingLink());
		hp.getPipelineLink().click();
		PipelinePage pp = new PipelinePage(driver);
		pp.getCreateNewPipelineBtn().click();
		pp.getRadiobtnSelection().click();
		String pipelineName = excelUtil.readExcelData("Pipeline", 2, 0);
		wUtil.selectByValue(pp.getSelectPipelineOpt(),pipelineName );
		pp.getCreateThisPipelineBtn().click();
		Thread.sleep(2000);
		String pipeName = driver.findElement(By.xpath("//h1")).getText();
		System.out.println(pipeName);
		Assert.assertEquals(pipeName.contains(pipelineName), true,"Pipeline not Created");
		ListenerUtility.test.log(Status.PASS,"Pipeline created successfully");
	}
}
