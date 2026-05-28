//package org.example.LoginPage;
//
//import org.example.ReadData.ExcelUtils;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.testng.Assert;
//import org.testng.annotations.*;
//
//import java.io.IOException;
//import java.net.PasswordAuthentication;
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//
//public class TestCases {
//    WebDriver driver;
//    pageLocators tst;
//    public static String path;
//    public int i=1;
//
//    @BeforeClass
//    @Parameters({"Browser","Url"})
//    public void createDriver(String browser,String url){
//
//        if(browser.equals("chrome")){
//            driver=new ChromeDriver();
//        }else if(browser.equals("edge")){
//            driver=new EdgeDriver();
//        }
//        driver.get(url);
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//    }
//
//    @DataProvider(name = "loginData")
//    public Object[][] getLoginData() {
//        path="C:\\Users\\2478501\\IdeaProjects\\OrangeHRM\\src\\main\\java\\Data\\TestData.xlsx";
//        return ExcelUtils.getTestData(path,"login");
//    }
//
//
//    @Test(dataProvider = "loginData")
//    public void setCredentials(String name, String pass,String exp) throws IOException {
//        tst=new pageLocators(driver);
//        tst.enterUserName(name);
//        tst.enterPassword(pass);
//        tst.clickLoginButton();
//        String currhandle=driver.getWindowHandle();
//        ArrayList<String> array= (ArrayList<String>) driver.getWindowHandles();
//        for(String s:array){
//            if(!s.equals(currhandle)){
//                driver.switchTo().window(s);
//                break;
//            }
//        }
//        String msg;
//        String link=driver.getCurrentUrl();
//        Assert.assertNotNull(link);
//        if(link.contains("DashBoard")){
//            msg="Login Successful";
//            ExcelUtils.setCellDatas(path,0,0,3,msg);
//            ExcelUtils.setCellDatas(path,0,i,4,"Pass");
//            ExcelUtils.fillGreenColor(path,"login",i,4);
//            i++;
//            tst.clickLoginButton();
//            driver.switchTo().window(currhandle);
//            Assert.assertTrue(true);
//        }else{
//            msg="Invalid credentials";
//            ExcelUtils.setCellDatas(path,0,0,3,msg);
//            ExcelUtils.setCellDatas(path,0,i,4,"Fail");
//            ExcelUtils.fillRedColor(path,"login",i,4);
//            i++;
//            tst.clickLoginButton();
//            driver.switchTo().window(currhandle);
//            Assert.fail();
//        }
//    }
//
//    @AfterClass
//    public void tearDown(){
//        driver.close();
//    }
//
//
//
//}


package org.example.LoginPage;

import org.example.ReadData.ExcelUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.IOException;
import java.time.Duration;

public class TestCases {
    WebDriver driver;
    pageLocators tst;
    public static String path;
    public int i = 1; // Start at 1 to skip the header row in Excel

    @BeforeClass
    @Parameters({"Browser", "Url"}) // Fix 1: "Url" matches testng.xml exactly
    public void createDriver(String browser, String url) {
        if (browser.equals("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equals("edge")) {
            driver = new EdgeDriver();
        }
        driver.get(url);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        path = "C:\\Users\\2478734\\Downloads\\OrangeHRM\\OrangeHRM\\src\\main\\java\\Data\\TestData.xlsx";
        // Pass colCount=2 to read only username+password columns.
        // The sheet may have extra result columns (Actual, Status) written by
        // previous runs — limiting to 2 prevents a DataProvider mismatch error.
        return ExcelUtils.getTestData(path, "login", 2);
    }

    @Test(dataProvider = "loginData")
    public void setCredentials(String name, String pass) throws IOException {
        tst = new pageLocators(driver);
        tst.enterUserName(name);
        tst.enterPassword(pass);
        tst.clickLoginButton();

        // Fix 5: Removed unnecessary window-switch logic.
        // OrangeHRM login does not open a new tab/window.
        String link = driver.getCurrentUrl();
        Assert.assertNotNull(link);

        if (link.contains("dashboard")) {
            // Fix 4: Write to column index 3 (actual) and 4 (status)
            ExcelUtils.setCellDatas(path, 0, i, 3, "Login Successful");
            ExcelUtils.setCellDatas(path, 0, i, 4, "Pass");
            ExcelUtils.fillGreenColor(path, "login", i, 4);
            tst.clickLogoutButton();
            i++;
            Assert.assertTrue(true);
        } else {
            // Fix 4: Write to column index 3 (actual) and 4 (status)
            ExcelUtils.setCellDatas(path, 0, i, 3, "Invalid credentials");
            ExcelUtils.setCellDatas(path, 0, i, 4, "Fail");
            ExcelUtils.fillRedColor(path, "login", i, 4);
            i++;
            Assert.fail();
        }
    }

    @AfterSuite
    public void tearDown() {
        driver.quit();
    }
}