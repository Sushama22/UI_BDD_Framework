package stepDefination;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import baseLayer.Base_Test;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import pageLayer.facobookLoginPage;
import utilsLayer.DriverManager;

public class facebookStepDefination  {
	
	 static WebDriver driver;

	
	@AfterStep
	public void screenshot(Scenario scenario) {
		driver=DriverManager.getInstance().getDriver();
		TakesScreenshot ts = (TakesScreenshot) driver;
		byte[] source = ts.getScreenshotAs(OutputType.BYTES);
		scenario.attach(source, "image/png", scenario.getName());

	}

	static facobookLoginPage loginPage;

	@Given("user is on login page")
	public void user_is_on_login_page() throws InterruptedException {
		Base_Test.setUp("Chrome");
		Thread.sleep(2000);
	}

	@When("user enter uname as {string}")
	public void user_enter_uname_as(String uname) throws InterruptedException {
		loginPage = new facobookLoginPage();
		loginPage.userEnterUsername(uname);
		Thread.sleep(2000);
	}

	@When("user enter pass as {string}")
	public void user_enter_pass_as(String pass) throws InterruptedException {
		loginPage.userEnterPassword(pass);
		Thread.sleep(2000);
	}

	@When("user click on login button")
	public void user_click_on_login_button() throws InterruptedException {
		loginPage.userClickOnLoginButton();
		Thread.sleep(2000);
	}

	@Then("user validate currentUrl of login page")
	public void user_validate_current_url_of_login_page() throws InterruptedException {

		Assert.assertEquals(loginPage.userValidateCurrentURL(),
				"https://www.facebook.com/login/device-based/regular/login/?login_attempt=1&lwv=100");
		Thread.sleep(2000);
	}

}
