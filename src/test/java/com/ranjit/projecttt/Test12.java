package com.ranjit.projecttt;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Test12 {

    public static void main(String[] args) {
        Properties props = new Properties();

        try {
            FileInputStream fis = new FileInputStream("C:\\Users\\ranjit.kumarbehera\\eclipse-workspace\\projecttt\\src\\test\\resources\\config.properties");
            props.load(fis);
        } catch (IOException e) {
            System.out.println("Failed to load config file: " + e.getMessage());
            return;
        }

        String baseURL = props.getProperty("baseURL");
        String phno = props.getProperty("phno");
        // Set path to ChromeDriver
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\ranjit.kumarbehera\\eclipse-workspace\\projecttt\\drivers\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get(baseURL);

        

        // Click login link
        try {
            WebElement loginLink = driver.findElement(By.xpath("//a[text()='Login']"));
            loginLink.click();
            Thread.sleep(2000); // Wait for login modal to appear
        } catch (Exception e) {
            System.out.println("Login link not found.");
        }

        // Fill in credentials
        try {
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
WebElement phnoo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[3]/div[1]/div[2]/div[1]/form[1]/div[1]/input[1]")));
phnoo.sendKeys(phno);



            WebElement loginBtn = driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[3]/div[1]/div[2]/div[1]/form[1]/div[3]/button[1]"));
            loginBtn.click();
        } catch (Exception e) {
            System.out.println("Failed to fill login form: " + e.getMessage());
        }
    }
}
