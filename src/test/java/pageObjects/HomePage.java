package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
@FindBy(xpath="//a[normalize-space()='Register']")
WebElement registerbtn;


@FindBy(xpath="//input[@name='username']")
WebElement txt_username;

@FindBy(xpath="//input[@name='password']")
WebElement txt_password;


@FindBy(xpath="//input[@value='Log In']")
WebElement  linkButton;

public void Clickreg() {
	registerbtn.click();
}

public void username(String uname) {
	txt_username.sendKeys(uname);
	
}
public void password(String pwd) {
	txt_password.sendKeys(pwd);
	
}


public void clickButton() {
	linkButton.click();
}
}
