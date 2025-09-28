package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC_01Register extends BaseClass {
	
@Test ( groups ={"smoke"})

public void register() {
	
	logger.info("starting of home Page");
	
	
	HomePage hp = new HomePage(driver);
	hp.Clickreg();
	
	
	
	logger.info("starting of RegisterPage");
	
	RegisterPage rg= new RegisterPage(driver);
	rg.firstName("Aditya");
	
	rg.lastName("Minhas");
	rg.addressName("1234 Zirakpur");
	rg.cityName("Chandigarh");
	rg.stateName("Chandigarh");
	rg.zipcodeNum("160122");
	rg.phoneNum("24672467");
	rg.ssnName("Bunny");
	rg.usernameName("bunny");
	rg.custPass("Password1234");
	rg.confPass("Password1234");
	rg.clickRegister();
	
	logger.info("end of register");
	
	
}

}
