package pageLayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseLayer.Base_Class;

public class facobookLoginPage extends Base_Class{

	
	@FindBy(name="email")
	private WebElement username;
	
	@FindBy(name="pass")
	private WebElement password;
	
	@FindBy(id="loginbutton")
	private WebElement loginBTN;
	
	public facobookLoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	//Assocated methods
	
	public void userEnterUsername(String uname)
	{
		element.sendKeys(username, uname);
	}
	public void userEnterPassword(String pass) 
	{
		element.sendKeys(password, pass);
	}
	public void userClickOnLoginButton() 
	{
		element.click(loginBTN);
	}
	public String userValidateCurrentURL() 
	{
		return driverUtil.getCurrentUrl();
	}
}
