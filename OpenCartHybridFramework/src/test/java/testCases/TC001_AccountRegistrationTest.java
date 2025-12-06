package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountRegisterationPage;
import pageObject.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	@Test(groups = {"Regression", "Master"})
	public void verify_account_registartion() {

		logger.info("***** Starting TC001_AccountRegistrationTest  ****");
		logger.debug("This is a debug log message");
		try {
			HomePage hm = new HomePage(driver);
			hm.clickMyaccount();
			logger.info("Clicked on MyAccount Link.. ");
			hm.clickRegister();
			logger.info("Clicked on Register Link.. ");

			AccountRegisterationPage ac = new AccountRegisterationPage(driver);
			logger.info("Providing customer details...");
			ac.setFirstName(randomStrings().toUpperCase());
			ac.setLastName(randomStrings().toUpperCase());
			ac.setEmail(randomStrings() + "@gmail.com");
			ac.setTelephoneNum(randomNumbers());

			// Here we are storing the password because if we use random method password and confirm password will not match

			String pwd = randomAlphaNumbers();
			ac.setPassword(pwd);
			ac.setCofirmPassword(pwd);
			ac.setPrivacyPolicy();
			ac.clickContinue();
			logger.info("Validating expected message..");
			String msg = ac.msgConfirmationMsg();
			
			if (msg.equals("Your Account Has Been Created!")) 
			{
				Assert.assertTrue(true);
				logger.info("Test Passed");
			} else
			{
				logger.error("Test failed:");
				Assert.assertTrue(false);
			}
		} 
		catch (Exception e) 
		{
			Assert.fail("Test failed:" + e.getMessage());
		} 
		finally 
		{
			logger.info("***** Finished TC001_AccountRegistrationTest *****");
		}
	}

}
