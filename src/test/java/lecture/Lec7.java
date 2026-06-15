package lecture;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Lec7 {
    public static void main(String[] args) throws IOException {
        // reading data from excel
        /*
            FilelnputStream fis = new FilelnputStream("data.xlsx");
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheetAt(0);
            String value = sheet.getRow(0).getCell(0).getStringCellValue();
         */

        //writing data
//        FileOutputStream fos = new FileOutputStream("C:\\Users\\2494393\\OneDrive - Cognizant\\Desktop\\Java-SDET\\Selenium\\seleniumWebDrivers\\src\\test\\java\\lecture\\files\\TestFile1.xlsx");
//        XSSFWorkbook wb = new XSSFWorkbook();
//        XSSFSheet sheet = wb.createSheet("login");
//
//        Scanner sc = new Scanner(System.in);
//        int rows = sc.nextInt();
//        int cols = sc.nextInt();
//        sc.nextLine();
//
//        for(int i=0;i<rows;i++){
//            XSSFRow currRow = sheet.createRow(i);
//            for(int j=0;j<cols;j++){
//                XSSFCell currCell = currRow.createCell(j);
//                currCell.setCellValue(sc.next());
//            }
//        }
//
//        wb.write(fos);
//        wb.close();
//        fos.close();
//        System.out.println("success");


        //reading
        FileInputStream fis=new FileInputStream("C:\\Users\\2494393\\OneDrive - Cognizant\\Desktop\\Java-SDET\\Selenium\\seleniumWebDrivers\\src\\test\\java\\lecture\\files\\TestFile1.xlsx");

        XSSFWorkbook workbook=new XSSFWorkbook(fis);
        XSSFSheet sheet=workbook.getSheet("TestFile1.xlsx");

        int rowcount=sheet.getLastRowNum();


        int cellcount=sheet.getRow(1).getLastCellNum();

        for(int i=0;i<=rowcount;i++){

            XSSFRow currentRow=sheet.getRow(i);
            for(int j=0;j<cellcount;j++){
                XSSFCell currentCell=currentRow.getCell(j);
                System.out.println(currentCell);
            }
        }

        workbook.close();
        fis.close();
        System.out.println("success");


    }
}
