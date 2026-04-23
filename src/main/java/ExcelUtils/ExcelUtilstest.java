package ExcelUtils;

public class ExcelUtilstest {

    public static void main(String[] args) {

        String excelpath = "data/testdata.xlsx";
        String sheetname = "sheet1";

        ExcelReadWrite excel = new ExcelReadWrite(excelpath, sheetname);
       int rowCount =  excel.getRowcount();

       for (int rowNum = 1; rowNum<rowCount; rowNum++) {


           for (int columnum =1; columnum<=2;columnum++){
                excel.getCellData(rowNum,columnum);

           }
//           excel.getCellData(1, 1);
//           excel.getCellData(1, 2);
       }




    }
}

