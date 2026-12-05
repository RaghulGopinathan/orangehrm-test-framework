package com.orangehrm.utilities;

import org.apache.poi.ss.formula.atp.Switch;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReaderUtility {

    public static List<String[]> getSheetData(String filePath, String sheetName) {
        List<String[]> data = new ArrayList<>();

        try (
                FileInputStream fis = new FileInputStream(filePath);
                Workbook workbook = new XSSFWorkbook(fis);
        ) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null)
                throw new IllegalArgumentException("Sheet " + sheetName + " is not found");

            for (Row row : sheet) {
                if (row.getRowNum() == 0) {
                    continue;
                }

                List<String> rowData = new ArrayList<>();
                for (Cell cell : row) {
                    rowData.add(getCellValue(cell));
                }

                data.add(rowData.toArray(new String[0]));

            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }

        return data;
    }

    private static String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();

            case NUMERIC: {
                if (DateUtil.isCellDateFormatted(cell))
                    return cell.getDateCellValue().toString();//this does not return primitive datatype, Date is like a class, we should use .toString()
                else
                    return String.valueOf((int) cell.getNumericCellValue()); //this is a primitive datatype so we should String.valueOf()
            }
            case BOOLEAN: {
                return String.valueOf(cell.getBooleanCellValue());
            }

            default:
                return "";
        }
    }
}
