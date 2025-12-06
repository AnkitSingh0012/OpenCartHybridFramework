/*
 Data is valid - login success - test pass - logout
 Data is invalid - login failed - test fail
 
 Data is invalid - login success - test fail - logout
 Dat is invalid - login failed - test pass
 */

package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDataDrivenTesting extends BaseClass
{
	@Test (dataProvider="LoginData", dataProviderClass=DataProviders.class, groups ="DataDriven")  // if dataprovide is present is other pacakage and class the we nned to use dataProviderClass=DataProviders.class 
	public void verify_LoginData(String email, String pwd, String exp) 
	{
		try
		{
		logger.info("***********Starting TC003_Login_DataDrivenTesting**********************");
		
		//HomePage
	      HomePage hp = new HomePage(driver);
		  hp.clickMyaccount();
		  hp.clickLogin();
				
		//LoginPage
		  LoginPage lp = new LoginPage(driver);
		  lp.setEmail(email);
		  lp.setPassword(pwd);
		  lp.clickLogin();
				
		//MyAccount
		  MyAccountPage mp = new MyAccountPage(driver);
		  boolean tragetpage = mp.isMyAccount();
		  
		  if(exp.equalsIgnoreCase("Valid"))              // Positive TestCase
		  {
			  if(tragetpage==true) 
			  {
			  mp.clickLogout();
			  Assert.assertTrue(true);
			  }
			  else
			  {
				  Assert.assertTrue(false);
			  }
		  }
		  if(exp.equalsIgnoreCase("Invalid"))        // Negative TestCase
		  {
			  if(tragetpage=true) 
			  {
				  mp.clickLogout();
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
			Assert.fail("An exception occured: "+ e.getMessage());
			
		}
		finally
		{
			logger.info("***********Ending TC003_Login_DataDrivenTesting**********************");
		}
		
	}

}
