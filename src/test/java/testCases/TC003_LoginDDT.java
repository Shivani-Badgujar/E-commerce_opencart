package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

//Data--> valid-->login success--> test pass-->Logout
//Data--> valid-->login failed-->test fail

//Data-->invalid-->login success-->test fail-->logout
//Data-->invalid-->login failed-->test pass


public class TC003_LoginDDT extends BaseClass {

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="datadriven")
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		logger.info("************ Starting TC003_LoginDDT ****************");
try {
		HomePage hp = new HomePage(driver);
		
		hp.clickMyAccount();
		logger.info("click on my account");

		hp.clickLogin();
		logger.info("click on Login");
		
		LoginPage lp = new LoginPage(driver);
		lp.getEmail(email);
		logger.info("Enter email");
		
		lp.getPassword(pwd);
		logger.info("Enter password");
		
		lp.getLogin();
		logger.info("click on Login");
		
		MyAccountPage  macc = new MyAccountPage(driver);
		Boolean targetPage = macc.verifyHeader();
		
		if(exp.equalsIgnoreCase("valid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(true);
				
			}
			else {
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(false);
				
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
}
catch(Exception e)
{
	Assert.fail();
}
		logger.info("************ Finished TC003_LoginDDT ****************");
		
	}
}
