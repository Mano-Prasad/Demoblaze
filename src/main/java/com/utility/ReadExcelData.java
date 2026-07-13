package com.utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.Assert;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ReadExcelData {

    public File file;
    public  Workbook wb;
    private Sheet sheet;
    private DataFormatter dataFormatter;
    public int lastCellNum;
    public int lastRowNum;

    public ReadExcelData() {
        try {
           file = new File("C:\\Users\\Mano\\Desktop\\IPT\\Day-11 [Data Driven]\\DataDriven_IPT.xlsx");
            wb = new XSSFWorkbook(file);
            sheet = wb.getSheet("Sheet2");
            dataFormatter = new DataFormatter();
        }
        catch (Exception e) {
            Assert.fail("ERROR : OCCURRED DURING READ EXCEL DATA" + e.getMessage());
        }
    }

    public String getParticularData(int r, int c) {

        String particularData = null;
        try {
            Row row = sheet.getRow(r);
            Cell cell = row.getCell(c);
            particularData = dataFormatter.formatCellValue(cell);

        } catch (Exception e) {
            Assert.fail("ERROR : OCCURRED DURING GET PARTICULAR DATA" + e.getMessage());
        }
        return particularData;
    }

    public int getAllRowNum() {
        try {
            lastRowNum = sheet.getLastRowNum();
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURRED GETTING ALL ROW NUMBER " + e.getMessage());
        }
        return lastRowNum;
    }

    public int getAllCellNum() {
        try {
            lastCellNum = sheet.getRow(0).getLastCellNum();

        } catch (Exception e) {
            Assert.fail("ERROR : OCCURRED GETTING ALL ROW NUMBER " + e.getMessage());
        }
        return lastCellNum;
    }

    public List<String> getAllData() {
       List<String> allDataList = new ArrayList<>();
        try {
            for (int i = 0; i <= getAllRowNum(); i++) {
                for (int j = 0; j < getAllCellNum(); j++) {
                    Cell cell = sheet.getRow(i).getCell(j);
                    allDataList.add(dataFormatter.formatCellValue(cell));
                }
            }
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURRED GETTING GET ALL DATA");
        }
        return allDataList;
    }

/*    public static void main(String[] args) {
        ReadExcelData ref = new ReadExcelData();
        System.out.println(ref.getParticularData(2, 0));

        System.out.println("No.of. Rows : " + ref.getAllRowNum());
        System.out.println("No.of Columns : " + ref.getAllCellNum());

        System.out.println("All Data :");
        List<String> allData = ref.getAllData();
        System.out.println(allData);
        allData.forEach(System.out::println);
    }

 */
}