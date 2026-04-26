package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;

public class TC003_login_DDT extends BaseTest {

    @Test(groups="datadriven",dataProvider="LoginData", dataProviderClass=utilities.Data_provider.class)
    public void loginTest(String username, String password, String res) {

        logger.info("***** Starting Login Test *****");

        try {

            HomePage homePage = new HomePage(driver);

            homePage.clickMyAccount();
            homePage.clickLogin();

            LoginPage loginPage = new LoginPage(driver);
            loginPage.setEmail(username);
            loginPage.setPassword(password);
            loginPage.clickLogin();

            Thread.sleep(2000);

            boolean targetPage = false;

            String header = loginPage.getMyAccountHeader();

            if(header != null && header.equals("My Account")) {
                targetPage = true;
            }

            if (res.equalsIgnoreCase("valid")) {

                if (targetPage) {
                    Assert.assertTrue(true);

                    // logout properly
                    homePage.clickMyAccount();
                    Thread.sleep(1000);
                    homePage.clickLogout();

                } else {
                    Assert.fail();
                }

            } else if (res.equalsIgnoreCase("invalid")) {

                if (!targetPage) {
                    Assert.assertTrue(true);
                } else {
                    Assert.fail();
                }
            }

        } catch (Exception e) {
            Assert.fail();
        }
    }
}