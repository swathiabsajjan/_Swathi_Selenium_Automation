package day2;

import java.io.FileInputStream;
import java.io.IOException;

 
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil
{

	private Sheet sheet;
	private FileInputStream workbook;
	public ExcelUtil(String filepath,String sheetName) throws IOException
	{
		FileInputStream fis = new FileInputStream(filepath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(sheetName);
	}
public int getRowCount()
{
	return sheet.getLastRowNum();
}
public String getcellData(int rowNum , int colNum)
{
	Row row = sheet.getRow(rowNum);
	return row.getCell(colNum).getStringCellValue();
}
public void close() throws IOException
{
	workbook.close();
}

}