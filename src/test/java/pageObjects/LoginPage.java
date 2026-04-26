package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BaseClass {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath="//input[@id='input-email']")
    WebElement email;

    @FindBy(xpath="//input[@id='input-password']")
    WebElement password;

    @FindBy(xpath="//input[@value='Login']")
    WebElement loginclick;

    @FindBy(xpath="//h2[normalize-space()='My Account']")
    WebElement myAccountHeader;

    // actions

    public void setEmail(String emailid) {
        email.clear();
        email.sendKeys(emailid);
    }

    public void setPassword(String pass) {
        password.clear();
        password.sendKeys(pass);
    }

    public void clickLogin() {
        loginclick.click();
    }

    public String getMyAccountHeader() {
        try {
            return myAccountHeader.getText();
        } catch (Exception e) {
            return null; // if not present
        }
    }
}