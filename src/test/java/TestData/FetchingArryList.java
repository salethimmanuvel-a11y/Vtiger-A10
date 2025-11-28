package TestData;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;
public class FetchingArryList {
		public String getSingleDataFromExcel(String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException{
			FileInputStream fis=new FileInputStream("‪C:\\Users\\ADMIN\\Downloads\\Untitled spreadsheet.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
			Cell c=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
			DataFormatter df=new DataFormatter();
			String value=df.formatCellValue(c);
			return value;
		}
		public ArrayList<String> getMultipleDataFromExcel(String sheetName,int startrowIndex,int startcellIndex) throws EncryptedDocumentException, IOException {
			FileInputStream fis=new FileInputStream("‪C:\\Users\\ADMIN\\Downloads\\Untitled spreadsheet.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet(sheetName);
			int lastRowNum=sh.getLastRowNum();
			DataFormatter df=new DataFormatter();
			ArrayList<String> a1=new ArrayList<String>(); 
			for(int i=startrowIndex;i<=lastRowNum;i++) {
				Row r=sh.getRow(i);
				int lastCellNum=r.getLastCellNum();
				for(int j=startcellIndex;j<lastCellNum;j++) {
					Cell c=r.getCell(j);
					String value=df.formatCellValue(c);
					a1.add(value);
				}
			}
			return a1;
			
			
		}
}