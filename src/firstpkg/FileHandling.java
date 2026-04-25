package firstpkg;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.util.Properties;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FileHandling {
	
	//code formatting - "ctrl + a" and then "ctrl+shift+f"

	public static void readexceldata() throws Exception {
		FileInputStream fis = new FileInputStream("./testdata/data.xlsx");

		XSSFWorkbook wb = new XSSFWorkbook(fis);

		XSSFSheet sh1 = wb.getSheet("register");
		
		int nr = sh1.getPhysicalNumberOfRows();  //nr=4
		
		for(int i=0; i<nr; i++)
		{
			XSSFRow row = sh1.getRow(i);  //i=0
			
			int nc = row.getPhysicalNumberOfCells(); //i=0, nc=2
			
			for(int j = 0; j<nc; j++)
			{
				XSSFCell col = row.getCell(j); 
				
				if(col.getCellType() == CellType.STRING)
				{
					System.out.print(col.getStringCellValue() + "     ");
				}
				
				else if(col.getCellType() == CellType.BOOLEAN)
				{
					System.out.print(col.getBooleanCellValue() + "     ");
				}
				
				else if(col.getCellType() == CellType.NUMERIC)
				{
					
					if(DateUtil.isCellDateFormatted(col))
					{
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						System.out.print(sdf.format(col.getDateCellValue())+"  ");
					}
					
					else
					{
						System.out.print(col.getNumericCellValue() + "     ");
					}
					
				}
				
				
				
			
				
			
			}
			
			System.out.println();
		}

		/*
		
		
		// first row
		XSSFRow row1 = sh1.getRow(0);

		XSSFCell col1 = row1.getCell(0); // first column
		System.out.print(col1.getStringCellValue() + "     ");
		XSSFCell col2 = row1.getCell(1); // second column
		System.out.print(col2.getStringCellValue() + "     ");

		// new line
		System.out.println();

		// second row
		XSSFRow row2 = sh1.getRow(1);

		XSSFCell col21 = row2.getCell(0); // first column
		System.out.print(col21.getStringCellValue() + "     ");
		XSSFCell col22 = row2.getCell(1); // second column
		System.out.print(col22.getStringCellValue() + "     ");
		XSSFCell col23 = row2.getCell(2); // second column
		System.out.print(col23.getStringCellValue() + "     ");

		 */
	}

	public static void readpropertiesfile() throws Exception {
		FileReader fr = new FileReader("./testdata/config.properties");

		Properties prop = new Properties();

		prop.load(fr);

		System.out.println(prop.get("BrowserName"));
		System.out.println(prop.get("ApplicationURL"));
		
		int table = 11;
		
		for(int i=1; i<table; i++)
		{
			System.out.println(i);
		}
		

	}

	public static void readtextdata() throws Exception {
		// File f = new File("C:\\TestData\\data.txt");

		File f = new File("./testdata/data.txt");

		FileReader fr = new FileReader(f);

		int r = fr.read();

		while (r != -1) // true
		{
			System.out.print((char) r);
			r = fr.read();
		}

	}

	public static void main(String[] args) throws Exception {
		readexceldata();
	}
}
