package com.ranjit.projecttt;
 
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 
public class test5 {
	 static WebDriver driver;
     @BeforeAll
     public static void launchBrowser() {
    	 driver=new ChromeDriver();
    	 System.out.println("browser launching...........");
     }
    @Test
    public void testCase1() {
    	 driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AdBytiOFZqFcWCBABKTvhirMqY0urZFJyzj-DSZy9xUXa5yInStwAMcgLdFZQbZGq_7E7mm31pmmSQ&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S1377405304%3A1753679846984453");
    	 driver.findElement(By.xpath("//*[@id=\"identifierId\"]")).sendKeys("jjudithsj@gmail.com");
     }
     @Test
     public void testCase2() {
    	 driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AdBytiOFZqFcWCBABKTvhirMqY0urZFJyzj-DSZy9xUXa5yInStwAMcgLdFZQbZGq_7E7mm31pmmSQ&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S1377405304%3A1753679846984453");
    	 driver.findElement(By.xpath("//*[@id=\"identifierId\"]")).sendKeys("judy@example.com");
     }
     @AfterAll
     public static void closeBrowser() {
    	 driver.quit();
    	 System.out.println("browser closing......");
     }
}
