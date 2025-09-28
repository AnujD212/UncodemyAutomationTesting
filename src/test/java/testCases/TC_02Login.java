package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_02Login extends BaseClass {
	
	
	@Test (groups= {"sanity"})
	public void verifyLogin() {
		
		try{
		
		HomePage hp=new HomePage(driver);
		hp.username(p.getProperty("username"));
		hp.password(p.getProperty("password"));
		hp.clickButton();
		
		MyAccountPage macc = new MyAccountPage(driver);
        boolean targetPage = macc.isMyaccountPageexist();
       Assert.assertTrue(targetPage, "Welcome bunny");
       logger.info("Login test case passed!");
   } catch (Exception e) {
       logger.error("Login test case failed due to exception: " + e.getMessage());
       Assert.fail("Test case failed due to exception: " + e.getMessage());
   }
		
	}
	
	

}
