package TestData;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		FileInputStream fis=new FileInputStream("‪C:\\Users\\ADMIN\\Downloads\\Untitled spreadsheet (1).xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Cell c=wb.createSheet("Animals").createRow(5).createCell(7);
		c.setCellValue("Tiger");
		FileOutputStream fos=new FileOutputStream("‪C:\\Users\\ADMIN\\Downloads\\Untitled spreadsheet (1).xlsx");
		wb.write(fos);
		
		
		

	}

}
