package com.practice.excel;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Q<No>. Read and Write Excel (Sheet1)
 *
 * Problem  : Read all rows from Sheet1 and write "PASS" in the Result column (C).
 * Scenario : Data-driven testing – test data in Excel, results written back.
 * Input    : Sheet1 rows (admin/admin123, user1/pass1)   Output: Column C = "PASS"
 *
 * Logic (best approach):
 *   1. FileInputStream → XSSFWorkbook, then close the input stream
 *   2. getSheet("Sheet1") → loop rows (<= lastRowNum) and cells (< lastCellNum)
 *   3. Read with DataFormatter; write with getCell / createCell + setCellValue
 *   4. FileOutputStream → workbook.write → close
 * Key line : workbook.write(fos);
 *
 * Trick to remember : "Fat Wolves Sleep Right Comfortably" → File, Workbook, Sheet, Row, Cell
 *   Read  → FIS → Workbook → Sheet → Row → Cell → DataFormatter
 *   Write → Cell.setCellValue → FOS → workbook.write
 */
public class Q01_ExcelReadWrite {

    private static final String PATH = "src/test/resources/testdata.xlsx";

    public static void readAndWrite(String path, String sheetName) throws IOException {
        // 📂 1. File → Workbook (then close the input stream)
        FileInputStream fis = new FileInputStream(path);
        Workbook workbook = new XSSFWorkbook(fis);
        fis.close();                                         // 🔓 release the file lock

        // 📄 2. Sheet
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) {                                  // 🛡️ null check first
            workbook.close();
            throw new IllegalArgumentException("Sheet not found: " + sheetName);
        }

        int lastRow = sheet.getLastRowNum();                 // index → use <=
        int colCount = sheet.getRow(0).getLastCellNum();     // count → use <
        DataFormatter formatter = new DataFormatter();

        // 🔁 3. Read row by row (skip header at row 0)
        for (int r = 1; r <= lastRow; r++) {
            Row row = sheet.getRow(r);
            if (row == null) continue;                       // 🛡️ blank row

            for (int c = 0; c < colCount; c++) {
                String value = formatter.formatCellValue(row.getCell(c)); // ★ KEY LOGIC – null-safe, any type → String
                System.out.print(value + " | ");
            }
            System.out.println();

            // ✍️ 4. Write into column C (index 2)
            Cell resultCell = row.getCell(2);
            if (resultCell == null) resultCell = row.createCell(2); // empty cell is null
            resultCell.setCellValue("PASS");
        }

        // 💾 5. Save memory → disk
        FileOutputStream fos = new FileOutputStream(path);
        workbook.write(fos);                                 // ★ KEY LOGIC – nothing saved without this
        fos.close();
        workbook.close();
    }

    public static void main(String[] args) throws IOException {
        readAndWrite(PATH, "Sheet1");
        // Expected console:
        // admin | admin123 |  |
        // user1 | pass1 |  |
        // Expected file: C2 = PASS, C3 = PASS
    }
}