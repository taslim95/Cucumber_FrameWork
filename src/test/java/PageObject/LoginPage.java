package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver lDriver;//local driver

	public LoginPage(WebDriver rDriver)
	{
		lDriver=rDriver;//initialize Driver
		PageFactory.initElements(rDriver,this);
	}
	//identify web Elements using @FindBy 
	@FindBy(id="user-name")//for email textField //  //Email
	WebElement email;
	
	@FindBy(id="password")//for Password Text field // //Password
	WebElement password;
	
	@FindBy(id="login-button")// For Login Button  //xpath="//button[@type='submit']"
	WebElement loginBtn;
	
	 @FindBy(id="react-burger-menu-btn")//for logout Button //linkText="Logout"
	 WebElement logout;
	
	//now create Action  Methods on the basis of Web elements
	public void enterEmail(String emailAdd)
	{
		email.clear();
		email.sendKeys(emailAdd);
	}
	public void enterPassword(String pwd)
	{
		password.clear();
		password.sendKeys(pwd);
	}
	public void clickOnLoginBtn()
	{
		loginBtn.click();
	}
	public void clickOnLogOutBtn()
		{
		logout.click();

		lDriver.findElement(By.xpath("//a[@id='logout_sidebar_link']")).click();
	}
}
