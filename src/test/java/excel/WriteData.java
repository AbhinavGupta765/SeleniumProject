package excel;

import java.io.FileOutputStream;
import org.apache.poi.xssf.usermodel.*;

public class WriteData {

    public static void main(String[] args) throws Exception {
        String path = System.getProperty("user.dir") + "/src/test/java/testData/myfile.xlsx";

        FileOutputStream file = new FileOutputStream(path);

        // Create workbook and sheet
        XSSFWorkbook wb = new XSSFWorkbook();
        XSSFSheet sheet = wb.createSheet("Data");
        XSSFRow row1 = sheet.createRow(0);
        row1.createCell(0).setCellValue("Java");
        row1.createCell(1).setCellValue(19);
        row1.createCell(2).setCellValue("Automation");
        XSSFRow row2 = sheet.createRow(1);
        row2.createCell(0).setCellValue("Python");
        row2.createCell(1).setCellValue(20);
        row2.createCell(2).setCellValue("Automation");
        XSSFRow row3 = sheet.createRow(2);
        row3.createCell(0).setCellValue("C#");
        row3.createCell(1).setCellValue(18);
        row3.createCell(2).setCellValue("Automation");

        wb.write(file);
        wb.close();
        file.close();

        System.out.println("Excel file created at: " + path);
    }
}