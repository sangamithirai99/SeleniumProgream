package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDatafromMultiplefile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream file=new FileInputStream("./src\\test\\resources\\excelAdvSelenium.xlsx");
		Workbook wb = WorkbookFactory.create(file);
		Sheet sheet = wb.getSheet("Sheet2");
		int rowcount = sheet.getLastRowNum();
		for(int row=1;row<=rowcount;row++) {
			String value = sheet.getRow(row).getCell(1).getStringCellValue();
			System.out.println(value);
			
		}

	}

}
