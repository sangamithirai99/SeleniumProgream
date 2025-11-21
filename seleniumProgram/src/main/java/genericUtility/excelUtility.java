package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excelUtility {
	public String toReadDataFromExcel(String sheetname,int rownum,int cellnum) throws EncryptedDocumentException, IOException {
	

	FileInputStream file1=new FileInputStream("./src\\test\\resources\\excelAdvSelenium.xlsx");
	Workbook wb = WorkbookFactory.create(file1);
	String data = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
	return data;

}
}