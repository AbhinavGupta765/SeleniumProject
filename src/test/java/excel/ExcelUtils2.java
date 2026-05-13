package excel;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils2 {

    private Workbook workbook;
    private Sheet sheet;

    public ExcelUtils2(String filePath, String sheetName) {

        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);

            // 🔍 Debug: print available sheets
            int totalSheets = workbook.getNumberOfSheets();
            System.out.println("Total sheets: " + totalSheets);

            for (int i = 0; i < totalSheets; i++) {
                System.out.println("Sheet found: " + workbook.getSheetName(i));
            }

            sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("❌ Sheet NOT found: " + sheetName);
            }

        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to load Excel file: " + filePath, e);
        }
    }

    public int getRowCount() {
        if (sheet == null) {
            throw new RuntimeException("❌ Sheet is NULL.");
        }
        return sheet.getPhysicalNumberOfRows();
    }

    public String getCellDataByColumnName(int rowNum, String columnName) {

        Row headerRow = sheet.getRow(0);
        if (headerRow == null) {
            throw new RuntimeException("❌ Header row missing");
        }

        int colIndex = -1;

        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            Cell cell = headerRow.getCell(i);

            if (cell != null &&
                cell.getStringCellValue().trim().equalsIgnoreCase(columnName)) {
                colIndex = i;
                break;
            }
        }

        if (colIndex == -1) {
            throw new RuntimeException("❌ Column NOT found: " + columnName);
        }

        Row row = sheet.getRow(rowNum);
        if (row == null) return "";

        Cell cell = row.getCell(colIndex);
        if (cell == null) return "";

        return cell.toString();
    }

    public void close() {
        try {
            if (workbook != null) workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}