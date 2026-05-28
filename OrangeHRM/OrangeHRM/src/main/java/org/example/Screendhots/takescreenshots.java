package org.example.Screendhots;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class takescreenshots {

    // screenshots/ folder sits at the project root — easy to find in IntelliJ
    private static final String SCREENSHOT_DIR =
            System.getProperty("user.dir") + File.separator + "screenshots";

    public static void capture(WebDriver driver, String testCaseName) {
        try {
            // 1. Create the screenshots folder if it does not exist
            Path dir = Paths.get(SCREENSHOT_DIR);
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
                System.out.println("[SCREENSHOT] Created folder: " + SCREENSHOT_DIR);
            }

            // 2. Build filename:  TC_001_LoginButton_20260408_113045.png
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String safeName  = testCaseName.replaceAll("[^a-zA-Z0-9_\\-]", "_");
            String fileName  = safeName + "_" + timestamp + ".png";

            // 3. Capture screenshot into a temp file
            File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // 4. Copy to target (reliable cross-platform)
            Path targetPath = dir.resolve(fileName);
            Files.copy(sourceFile.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("[SCREENSHOT] Saved → screenshots/" + fileName);

        } catch (Exception e) {
            System.out.println("[SCREENSHOT][ERROR] Could not save screenshot '"
                    + testCaseName + "': " + e.getMessage());
        }
    }
}
