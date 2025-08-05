package com.ranjit.projecttt;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.*;
 
public class test6 {
 
    EdgeDriver driver;
   // Actions actions=new Actions(driver);
 
    // 1. Setup ChromeDriver path
    @BeforeSuite
    public void setupDriverPath() {
        System.setProperty("webdriver.edge.driver", "drivers//msedgedriver.exe");
    }
 
    // 2. Launch browser
    @BeforeClass
    public void launchBrowser() {
        driver = new EdgeDriver ();
        driver.manage().window().maximize();
    }
 
    // 3. Navigate to SauceDemo
    @BeforeMethod 
    public void navigateToSite() {
        driver.get("https://www.saucedemo.com/");
    }
 
    // 4. Enter username
    public void enterUsername(String username)  {
        driver.findElement(By.id("user-name")).sendKeys(username);
    }
 
    // 5. Enter password
    public void enterPassword(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }
 
    // 6. Click login
    public void clickLogin() {
        driver.findElement(By.id("login-button")).click();
    }
    
    public void clickCheckout() {
    	driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
    }
    
//    @Test(enabled=false)
//    public void testToskip() {
//    	
//    	System.out.println("This test will be skipped");
//    }
    
    
 
    // 7. Validate login success
    @Test(groups= {"Smoke"})//(priority=2)
    public void userName() throws InterruptedException{
    	Thread.sleep(1000);
        enterUsername("standard_user");
    }
    @Test(groups= {"regression"})//(priority=1)
    public void password() throws InterruptedException{
    	Thread.sleep(1000);
    	enterPassword("secret_sauce");
    }
    @Test(groups= {"Smoke","regression"})//(priority=3)
  public void testToLogin()throws InterruptedException {
  	Thread.sleep(1000); 
  	enterUsername("standard_user");
  	enterPassword("secret_sauce");
        clickLogin();
       // clickCheckout();
        //Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Login failed or did not redirect to inventory page");
        //clickCheckout();
        
    }
//    @Test(enabled=false)
//    public void testToskip()throws InterruptedException {
//    	Thread.sleep(1000);
//    	enterPassword("secret_sauce");
//    	System.out.println("ignored");
//    }

 
    // 8. Logout (optional)
    //@AfterMethod
//   public void logoutIfLoggedIn() {
//       try {
//           driver.findElement(By.id("react-burger-menu-btn")).click();
//            Thread.sleep(2000);
//            driver.findElement(By.id("logout_sidebar_link")).click();
//           Thread.sleep(2000);
////    WebElement cc=driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[3]/a[1]"));
////    actions.doubleClick(cc).perform();
//    Thread.sleep(2000);
//           
//      } catch (Exception e) {
//         System.out.println("Logout skipped: " + e.getMessage());
//        }
//   }
// 
//    // 9. Close browser
//    @AfterClass
//    public void closeBrowser() throws InterruptedException {
//    	Thread.sleep(1000);
//        if (driver != null) {
//            driver.quit();
//            System.out.println("Browser closed");
//        }
    }
 
 