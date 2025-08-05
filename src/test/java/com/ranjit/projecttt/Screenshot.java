package com.ranjit.projecttt;
 
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.apache.commons.io.FileUtils;
 
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
 
public class Screenshot {
    public static void main(String[] args) {
        System.setProperty("webdriver.edge.driver", "C:\\Users\\ranjit.kumarbehera\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
 
        try {
            driver.get("https://www.flipkart.com");
 
            // Take screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
 
            // Generate timestamp
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
 
//            file path with timestamp
            String filePath = "C:\\Users\\ranjit.kumarbehera\\eclipse-workspace\\projecttt\\Screenshot_" + timestamp + ".png";
 
            // Save screenshot
            FileUtils.copyFile(src, new File(filePath));
 
            System.out.println("Screenshot saved successfully at: " + filePath);
        } catch (IOException e) {
            System.out.println("Failed to save screenshot.");
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
 
 