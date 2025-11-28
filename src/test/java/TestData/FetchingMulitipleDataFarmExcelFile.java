package TestData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchingMulitipleDataFarmExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		FileInputStream fis=new FileInputStream("‪C:\\Users\\ADMIN\\Downloads\\Untitled spreadsheet.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet s=wb.getSheet("Animal");
		int lastRowNum=s.getLastRowNum();
		DataFormatter df= new DataFormatter();
		
		for(int i=3;i<=lastRowNum;i++)
		{
			Row r=s.getRow(i);
			int lastCellNum=r.getLastCellNum();
//			System.out.println(r.getLastCellNum());
			
		for(int j=0;j<lastCellNum;j++)
		{
			Cell c=r.getCell(j);
			String value=df.formatCellValue(c);
			System.out.println(value+"");
		}
		System.out.println();
		}
		
		return;

	}

}
