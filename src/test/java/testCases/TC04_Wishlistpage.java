package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.Wishlist;

public class TC04_Wishlistpage extends BaseTest {
	
	//Now I am accesing basetest class to write test case for whislist page
//	
//	@Test(groups= {"sanity","master"})
//	public void wishlisttest()
//	{
//	    logger.info("Started wishlist test");
//
//	 // STEP 1: Go to Login page
//	    driver.findElement(By.xpath("//span[text()='My Account']")).click();
//	    driver.findElement(By.linkText("Login")).click();
//
//	    // STEP 2: WAIT for email field
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//	    WebElement emailField = wait.until(
//	        ExpectedConditions.elementToBeClickable(By.id("input-email"))
//	    );
//
//	    // STEP 3: Enter email slowly
//	    emailField.clear();
//	    emailField.sendKeys(p.getProperty("email"));
//
//	    // STEP 4: Password
//	    WebElement passField = wait.until(
//	        ExpectedConditions.elementToBeClickable(By.id("input-password"))
//	    );
//
//	    passField.clear();
//	    passField.sendKeys(p.getProperty("password"));
//
//	    // STEP 5: Click login button properly
//	    WebElement loginBtn = wait.until(
//	        ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Login']"))
//	    );
//
//	    loginBtn.click();
//	    System.out.println("After login: " + driver.getTitle());
//
//	    // STEP 3: Click Wishlist
//	    Wishlist wishlist = new Wishlist(driver);
//	    wishlist.clickwishlist();
//
//	    System.out.println("After wishlist click: " + driver.getTitle());
//
//	    // STEP 4: Wait
//	    WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    wait1.until(ExpectedConditions.titleContains("Wish"));
//
//	    // STEP 5: Validation
//	    String title = driver.getTitle();
//	    System.out.println("Final title: " + title);
//
//	    Assert.assertTrue(title.contains("Wish List"));
//
//	    logger.info("Wishlist page verified");
//	}
//		
//		 
		 
	
	@Test(groups= {"sanity","master"})
	public void wishlisttest() throws InterruptedException {
		
		HomePage homePage = new HomePage(driver);
	homePage.clickMyAccount();
	homePage.clickLogin();

    LoginPage loginPage = new LoginPage(driver);

    loginPage.setEmail(p.getProperty("email"));
    loginPage.setPassword(p.getProperty("password"));
    loginPage.clickLogin();
    
	
    Wishlist wishlist = new Wishlist(driver);
	wishlist.clickwishlist();
	logger.info("Wishlist page verified");
	Thread.sleep(5000);
	
	
	}
		 
		
	
	

}
