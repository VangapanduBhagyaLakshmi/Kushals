//package genericUtility;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//
//import org.apache.poi.EncryptedDocumentException;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//
//public class ExcelFileUtility {
//
//	
//	public String toReadDataFromExcelFile(String sheetName, int rowNum, int cellNum) throws EncryptedDocumentException, IOException {
//		FileInputStream fis= new FileInputStream("./src/test/resources/TestScriptData.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
//		wb.close();
//		return data;
//	}
//	
//	public long toReadDataFromExcelFileForPinCodeAndPhNo(String sheetName, int rowNum, int cellNum) throws EncryptedDocumentException, IOException {
//		FileInputStream fis=new FileInputStream("./src/test/resources/TestScriptData.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		double data = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getNumericCellValue();
//		return (long) data;
//	}
//}





package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {

    /**
     * Reads any type of data (String, Number, Date) from Excel 
     * and returns it as String
     */
    public String toReadDataFromExcelFile(String sheetName, int rowNum, int cellNum) 
            throws EncryptedDocumentException, IOException {
        
        FileInputStream fis = new FileInputStream("./src/test/resources/TestScript1.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

        DataFormatter formatter = new DataFormatter(); // ✅ handles all types
        String data = formatter.formatCellValue(wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum));

        wb.close();
        return data;
    }
}


