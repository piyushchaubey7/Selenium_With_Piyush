package Advanced;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

    public static void main(String[] args) throws Exception {
    	FileInputStream fis =
    		    new FileInputStream("./src/test/resources/LoginData.xlsx");

        Workbook wb = new XSSFWorkbook(fis);

        Sheet sheet = wb.getSheet("Login");

        Row row = sheet.getRow(1);

        Cell cell1 = row.getCell(0);
        Cell cell2 = row.getCell(1);

        System.out.println(cell1.getStringCellValue());
        System.out.println(cell2.getStringCellValue());

        wb.close();
    }
}