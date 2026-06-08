package Advanced;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadAllData {

    public static void main(String[] args) throws Exception {
    	FileInputStream fis =
    		    new FileInputStream("./src/test/resources/LoginData.xlsx");
        Workbook wb = new XSSFWorkbook(fis);

        Sheet sheet = wb.getSheet("Login");

        int rowCount = sheet.getLastRowNum();

        for(int i=1;i<=rowCount;i++)
        {
            Row row = sheet.getRow(i);

            String username =
                    row.getCell(0).getStringCellValue();

            String password =
                    row.getCell(1).getStringCellValue();

            System.out.println(username+"  "+password);
        }

        wb.close();
    }
}