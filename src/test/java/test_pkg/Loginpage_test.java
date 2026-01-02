package test_pkg;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import base_package.Base_class;

public class Loginpage_test extends Base_class {

    @Test(groups = "login")
    public void loginTest() throws Exception {

        FileInputStream f =
                new FileInputStream("C:\\Users\\jeevan\\Downloads\\testdataproject.xlsx");

        XSSFWorkbook wb = new XSSFWorkbook(f);
        XSSFSheet sh = wb.getSheet("login");

        DataFormatter df = new DataFormatter();
        int rowcount = sh.getLastRowNum();

        for (int i = 1; i <= rowcount; i++) {

            // ✅ Click Login link instead of reopening page
            loginobj.clickLoginLink();
            Thread.sleep(1500);

            String username = df.formatCellValue(sh.getRow(i).getCell(0));
            String password = df.formatCellValue(sh.getRow(i).getCell(1));

            System.out.println("Username = " + username);
            System.out.println("Password = " + password);

            loginobj.setUsername(username);
            loginobj.setPassword(password);
            loginobj.clicksignin();

            Thread.sleep(2000);

            String expurl = "https://openlibrary.org/people/jeevanichayan/books";
            String acturl = driver.getCurrentUrl();

            if (expurl.equals(acturl)) {
                System.out.println("Login successful");
            } else {
                System.out.println("Login failed");
            }
        }
    }
}
