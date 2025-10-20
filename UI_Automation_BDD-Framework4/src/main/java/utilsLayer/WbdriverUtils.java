package utilsLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import iHelper.IWebDriver;

public class WbdriverUtils implements IWebDriver {

	private WebDriver driver;
	
	public WbdriverUtils()
	{
		driver=DriverManager.getInstance().getDriver();
	}
	
	@Override
	public void get(String url) {
		// TODO Auto-generated method stub
		driver.get(url);
	}

	@Override
	public String getTitle() {
		// TODO Auto-generated method stub
		return driver.getTitle();
	}

	@Override
	public String getCurrentUrl() {
		// TODO Auto-generated method stub
		return driver.getCurrentUrl();
	}

	@Override
	public void to(String url) {
		// TODO Auto-generated method stub
		driver.navigate().to(url);
	}

	@Override
	public void forward() {
		// TODO Auto-generated method stub
		driver.navigate().forward();
	}

	@Override
	public void back() {
		// TODO Auto-generated method stub
		driver.navigate().back();
	}

	@Override
	public void refresh() {
		// TODO Auto-generated method stub
		driver.navigate().refresh();
	}

	@Override
	public void implicitlyWait(Duration d) {
		// TODO Auto-generated method stub
		driver.manage().timeouts().implicitlyWait(d);
	}

	@Override
	public void pageLoadTimeout(Duration d) {
		// TODO Auto-generated method stub
		driver.manage().timeouts().pageLoadTimeout(d);
	}

	@Override
	public void maximize() {
		// TODO Auto-generated method stub
		driver.manage().window().maximize();
	}

	@Override
	public void minimize() {
		// TODO Auto-generated method stub
		driver.manage().window().minimize();
	}

	@Override
	public void fullscreen() {
		// TODO Auto-generated method stub
		driver.manage().window().fullscreen();
	}

	@Override
	public void quit() {
		// TODO Auto-generated method stub
		driver.quit();
	}

	@Override
	public void close() {
		// TODO Auto-generated method stub
		driver.close();
	}

	@Override
	public void deleteAllCookies() {
		// TODO Auto-generated method stub
		driver.manage().deleteAllCookies();
	}

}
