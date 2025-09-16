package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	Workbook wb;
	public String readExcelData(String sheetName,int rowNum,int colNum) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/TestData/TestscriptData.xlsx");
		wb = WorkbookFactory.create(fis);
		return wb.getSheet(sheetName).getRow(rowNum).getCell(colNum).getStringCellValue();
	}
	
	public void writeExcelData(String sheetName, int rowNum, int colNum, String data) throws IOException
	{
		Sheet sheet = wb.getSheet(sheetName);
		 Row row = sheet.getRow(rowNum);
		 if(row==null)
		 {
			 row=sheet.createRow(rowNum);
		 }
		 Cell cell = row.getCell(colNum);
		 if(cell==null)
		 {
			 cell=row.createCell(colNum);
		 }
			cell.setCellValue(data);
			
			FileOutputStream fos = new FileOutputStream("./src/test/resources/TestData/TestscriptData.xlsx");
			wb.write(fos);
			fos.close();
			wb.close();
	}
}
