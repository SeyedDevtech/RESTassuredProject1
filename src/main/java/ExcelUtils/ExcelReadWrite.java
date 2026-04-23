package ExcelUtils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReadWrite {

    static XSSFWorkbook WORKBOOK;
    static XSSFSheet sheet;

    public ExcelReadWrite(String excelpath, String sheetname) {
        try {
            WORKBOOK = new XSSFWorkbook(excelpath);
            sheet = WORKBOOK.getSheet(sheetname);

        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println(e.getCause());
            e.printStackTrace();
        }
    }



    public static void getCellData(int Rownum,int columnum) {
            DataFormatter formatter = new DataFormatter( );

            Object firstName = formatter.formatCellValue(sheet.getRow(Rownum).getCell(columnum));
            Object lastName = formatter.formatCellValue(sheet.getRow(Rownum).getCell(columnum));
            Object subjectId = formatter.formatCellValue(sheet.getRow(Rownum).getCell(columnum));

            System.out.println("Name: " + firstName + " " + lastName);
            System.out.println("Subject ID: " + subjectId);


    }

    public int  getRowcount() {
            int rowcount = sheet.getPhysicalNumberOfRows();
            System.out.println("No of rows = " + rowcount);
            return rowcount;


    }
}