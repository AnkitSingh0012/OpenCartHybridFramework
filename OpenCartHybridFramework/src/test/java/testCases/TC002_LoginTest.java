package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass 
{
	@Test(groups={"Sanity","Master"})
	public void verify_login() 
	{
		logger.info("******* Staring TC_002_LoginTest********");
		try {
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		//LoginPage
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		//MyAccount
		MyAccountPage mp = new MyAccountPage(driver);
		boolean tragetpage = mp.isMyAccount();
		
		Assert.assertTrue(tragetpage);      //Assert.assertEquals(tragetpage, true, "Login Failed");
		}
		catch(Exception e) 
		{
			Assert.fail();
			logger.info("TC_002_LoginTest Failed");
		}
		logger.info("******* Completed TC_002_LoginTest********");

		
	}

}
