package com.capstone.bank.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtils {

    public static Object[][] readSheet(String excelPath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(excelPath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

            Iterator<Row> rowIterator = sheet.iterator();
            Row header = rowIterator.hasNext() ? rowIterator.next() : null;
            int cols = header != null ? header.getLastCellNum() : 0;

            List<Object[]> data = new ArrayList<>();
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Object[] rowData = new Object[cols];
                for (int c = 0; c < cols; c++) {
                    Cell cell = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    rowData[c] = getCellValue(cell);
                }
                data.add(rowData);
            }
            Object[][] array = new Object[data.size()][];
            for (int i = 0; i < data.size(); i++) array[i] = data.get(i);
            return array;
        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel: " + excelPath, e);
        }
    }

    private static Object getCellValue(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case BOOLEAN:
                return cell.getBooleanCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue();
                } else {
                    return cell.getNumericCellValue();
                }
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
            case _NONE:
            case ERROR:
            default:
                return "";
        }
    }
}
