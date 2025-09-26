package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	
@FindBy(xpath="//input[@id='input-firstname']")
WebElement txtFirstname;

@FindBy(xpath="//input[@id='input-lastname']")
WebElement txtLastname;

@FindBy(xpath="//input[@id='input-email']")
WebElement txtEmail;

@FindBy(xpath="//input[@id='input-telephone']")
WebElement txtTelephone;

@FindBy(xpath="//input[@id='input-password']")
WebElement txtPassword;

@FindBy(xpath="//input[@id='input-confirm']")
WebElement txtConfirmPassword;

@FindBy(xpath="//input[@name='agree']")
WebElement checkAgree;

@FindBy(xpath="//input[@value='Continue']")
WebElement btnConfirm;

////h1[normalize-space()='Your Account Has Been Created!']
@FindBy(xpath="//div[@id='content']/h1")
WebElement msgConfirm;

public void setFirstName(String fname)
{
	txtFirstname.sendKeys(fname);
}

public void setLastName(String lname)
{
	txtLastname.sendKeys(lname);
}

public void setEmail(String email)
{
	txtEmail.sendKeys(email);
}

public void setTelephone(String telephone)
{
	txtTelephone.sendKeys(telephone);
}

public void setPassword(String password)
{
	txtPassword.sendKeys(password);
}

public void setConfirmPassword(String password)
{
	txtConfirmPassword.sendKeys(password);
}

public void setPrivacyPolicy()
{
	checkAgree.click();
}

public void setContinue()
{
	btnConfirm.click();
}

public String getConfirmationMsg()
{
try {
	return(msgConfirm.getText());
	
}	catch(Exception e)
{
	return(e.getMessage());
}

}

}
