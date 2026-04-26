package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Wishlist extends BaseClass {

    public Wishlist(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath="//a[@id='wishlist-total']")
    WebElement wishlist;

    @FindBy(xpath="//a[normalize-space()='Continue']")
    WebElement continuebtton;

    
    //action methods
    public void clickwishlist() {
        wishlist.click();
    }

    public void clickcontinue() {
        continuebtton.click();
    }
}