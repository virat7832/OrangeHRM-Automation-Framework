package org.example.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected static final String DATA_FILE_PATH =
            System.getProperty("user.dir")
                    + "/src/main/java/Data/TestData.xlsx";

    @BeforeClass
    @Parameters({"Browser", "Url"})
    public void setUp(String browser, @Optional("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login") String url) {

        System.out.println("============================================================");
        System.out.println("[SETUP] Launching browser : " + browser.toUpperCase());
        System.out.println("[SETUP] Target URL        : " + url);
        System.out.println("============================================================");

        // Multi-browser handling
        switch (browser.toLowerCase().trim()) {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            default:
                System.out.println("[WARNING] Unknown browser '" + browser + "'. Defaulting to Chrome.");
                driver = new ChromeDriver();
                break;
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get(url);
        System.out.println("[SETUP] Browser ready. Page loaded.");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("[TEARDOWN] Browser closed successfully.");
        }
    }
}
