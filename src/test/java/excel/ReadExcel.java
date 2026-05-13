package excel;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

    public static void main(String[] args) throws Exception {

        // Path to Excel file
        String path = System.getProperty("user.dir") + "/src/test/java/testData/dataSheet.xlsx";

        // Open file input stream
        FileInputStream file = new FileInputStream(path);

        // Open workbook
        XSSFWorkbook wb = new XSSFWorkbook(file);

        // Get first sheet
        XSSFSheet sh = wb.getSheetAt(0);

        // Get number of rows and columns
        int rows = sh.getLastRowNum(); // 0-based index
        int cells = sh.getRow(0).getLastCellNum(); // count of cells in first row

        System.out.println("Rows: " + (rows + 1)); // add 1 because index starts from 0
        System.out.println("Cells: " + cells);
        System.out.println("----------------------------");

        // Loop through rows
        for (int i = 0; i <= rows; i++) {
            XSSFRow row = sh.getRow(i);

            if (row == null) {
                continue; // skip empty rows
            }

            // Loop through columns
            for (int j = 0; j < cells; j++) {
                XSSFCell cell = row.getCell(j);

                if (cell != null) {
                    System.out.print(cell.toString() + " | ");
                } else {
                    System.out.print("EMPTY | ");
                }
            }

            System.out.println(); 
        }

     
        wb.close();
        file.close();
    }
}