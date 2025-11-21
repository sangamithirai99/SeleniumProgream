package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class writngDataBackToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream file=new FileInputStream("S:\\\\selenium notes\\\\AdvanceSelenium\\\\excelAdvSelenium.xlsx");
		Workbook wb=WorkbookFactory.create(file);
		Sheet sh = wb.getSheet("Sheet3");
		Cell cell = sh.getRow(1).getCell(4);
		cell.setCellValue("pass");
		FileOutputStream fos=new FileOutputStream("S:\\\\selenium notes\\\\AdvanceSelenium\\\\excelAdvSelenium.xlsx");
		wb.write(fos);
		wb.close();
	}

}
