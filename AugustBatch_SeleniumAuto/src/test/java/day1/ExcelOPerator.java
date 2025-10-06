package day1;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelOPerator 
{

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		FileInputStream file = new FileInputStream("C:\\Users\\karth\\eclipse-workspace\\AugustBatch_SeleniumAuto\\Files\\Newone.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int totrow = sheet.getLastRowNum();
		int totcell = sheet.getRow(totrow).getLastCellNum();
		
		System.out.println(totrow);
		System.out.println(totcell);
		
		for(int r = 0; r < totrow; r++)
		{
			XSSFRow currentrow = sheet.getRow(r);
			for(int c = 0; c < totcell; c++)
			{
				XSSFCell cell = currentrow.getCell(r);
				System.out.println(cell.toString()+"\t");
				
			}
			System.out.println();
		}
		workbook.close();
		file.close();
	}

}
