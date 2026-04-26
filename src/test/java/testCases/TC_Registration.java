package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Registrationform;
import utilities.RandomEmailGenerator;

public class TC_Registration extends BaseTest {

    @Test(groups = { "regression", "master" })
    public void registrationTest() {

        logger.info("Starting registration test");

        try {
        	HomePage homePage = new HomePage(driver);

        	homePage.clickMyAccount();
        	homePage.clickRegister();   // correct navigation

            logger.info("Navigated to registration page");

            Registrationform registrationForm = new Registrationform(driver);

            registrationForm.setFirstName("john");
            registrationForm.setLastName("Doe");

            String randomEmail = RandomEmailGenerator.generateRandomEmail();
            registrationForm.setEmail(randomEmail);

            registrationForm.setTelephone("9876543210");
            registrationForm.setPassword("12345");
            registrationForm.setConfirmPassword("12345");
            registrationForm.clickPrivacy();
            registrationForm.clickContinue();

            logger.info("Registration form submitted");

            // ✅ Assertion
            String confirmationMsg = registrationForm.getConfirmationMessage();

            if (confirmationMsg.equals("Your Account Has Been Created!")) {
                logger.info("Test Passed");
                Assert.assertTrue(true);
            } else {
                logger.error("Test Failed");
                Assert.assertTrue(false);
            }

        } catch (Exception e) {
            logger.error("Error during registration test: " + e.getMessage());
            Assert.fail(); // 🔥 ensures test fails
        }
    }
}