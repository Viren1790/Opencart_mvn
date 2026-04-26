package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import utilities.ConfigReader;
import org.testng.Assert;

public class TC_Logintest extends BaseTest {

    ConfigReader config = new ConfigReader();

    @Test(dataProvider = "LoginData", groups={"sanity", "master"})
    public void loginTest(String username, String password, String expectedResult) {

        logger.info("Starting login test with: " + username);

        try {
        	HomePage homePage = new HomePage(driver);

        	homePage.clickMyAccount();
        	homePage.clickLogin();

            LoginPage loginPage = new LoginPage(driver);

            loginPage.setEmail(username);
            loginPage.setPassword(password);
            loginPage.clickLogin();
Thread.sleep(2000);
boolean targetPage = loginPage.getMyAccountHeader().equals("My Account");
            if (expectedResult.equalsIgnoreCase("valid")) {
                Assert.assertTrue(targetPage);
            } else {
                Assert.assertFalse(targetPage);
            }

        } catch (Exception e) {
            Assert.fail();
        }
    }
}