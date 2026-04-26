package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.By;

public class Registrationform extends BaseClass {


	public Registrationform(WebDriver driver) {
		super(driver);
	}
			
		
				//in this class i will add all the regstration from feild
				@FindBy(xpath="//input[@id='input-firstname']")
				WebElement firstname;
				
				@FindBy(xpath="//input[@id='input-lastname']")
				WebElement lastname;
				
				@FindBy(xpath="//input[@id='input-email']")
				WebElement email;
				
				@FindBy(xpath="//input[@id='input-telephone']")
				WebElement telephone;
				
				@FindBy(xpath="//input[@id='input-password']")
				WebElement password;
				
				@FindBy(xpath="//input[@id='input-confirm']")
				WebElement confirmpassword;
				
				@FindBy(xpath="//label[normalize-space()='Yes']")
				WebElement subscribe;
				
				@FindBy(xpath="//input[@name='agree']")
				WebElement privacy;
				
				@FindBy(xpath="//input[@value='Continue']")
				WebElement continuebutton;
				
				By msgConfirmation = By.xpath("//div[@id='content']/h1");
				
				
		//Action methods   

			  public void setFirstName(String fname) {
			        firstname.sendKeys(fname);
			    }

			    public void setLastName(String lname) {
			        lastname.sendKeys(lname);
			    }

			    public void setEmail(String mail) {
			        email.sendKeys(mail);
			    }

			    public void setTelephone(String phone) {
			        telephone.sendKeys(phone);
			    }

			    public void setPassword(String pwd) {
			        password.sendKeys(pwd);
			    }

			    public void setConfirmPassword(String cpwd) {
			        confirmpassword.sendKeys(cpwd);
			    }

			    public void clickPrivacy() {
			        privacy.click();
			    }

			    public void clickContinue() {
			        continuebutton.click();
			    }
			    public String getConfirmationMessage() {
			        try {
			            return driver.findElement(msgConfirmation).getText();
			        } catch (Exception e) {
			            return e.getMessage();
			        }
			    }
			    
			    }
