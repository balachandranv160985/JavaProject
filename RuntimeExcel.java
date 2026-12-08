
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class RuntimeExcel {

    public static void main(String[] args) {

        //Scanner sc = new Scanner(System.in);
        String activityName = args[0];
        String time = args[1];
        String ssn= args[2];
        String count = args[3];
        

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("HE Activity Details");

        // Create header row
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ACTIVITY");
        header.createCell(1).setCellValue("TIME");
        header.createCell(2).setCellValue("SSN");
        header.createCell(3).setCellValue("TOTAL");

        //System.out.print("Enter Total Number of Rows in Excel: ");
        //int count = sc.nextInt();
        //sc.nextLine();

        // Get runtime input
        //for (int i = 1; i <= count; i++) {

           /* System.out.println("\nEnter Student " + i + " Details");

            System.out.print("Enter the Activity Name: ");
            int activityName = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Time: ");
            String time = sc.nextLine();

            System.out.print("Enter SSN: ");
            int ssn = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Total: ");
            String total = sc.nextLine();*/

            // Write data into Excel
            Row row = sheet.createRow(1);

            row.createCell(0).setCellValue(activityName);
            row.createCell(1).setCellValue(time);
            row.createCell(2).setCellValue(ssn);
            row.createCell(3).setCellValue(count);
       // }

        // Auto-size columns
        for (int i = 0; i < 4; i++) {
            sheet.autoSizeColumn(i);
        }

        String outputPath = System.getenv("WORKSPACE")
        + "\\StudentData.xlsx";

/*FileOutputStream fos =
    new FileOutputStream(outputPath);*/

        // Save Excel file
        try (FileOutputStream fos =
                     new FileOutputStream(outputPath)) {

            workbook.write(fos);

            System.out.println("activityName:: "+activityName);
            System.out.println("time:: "+activityName);
            System.out.println("ssn:: "+activityName);
            System.out.println("count:: "+activityName);

            System.out.println(
                "\nExcel file StudentData.xlsx created successfully!");

        } catch (IOException e) {
            e.printStackTrace();

        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            //sc.close();
        }
    }
}
