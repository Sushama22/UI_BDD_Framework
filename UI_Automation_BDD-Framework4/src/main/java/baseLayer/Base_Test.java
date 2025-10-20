package baseLayer;

import java.time.Duration;

import utilsLayer.DriverManager;
import utilsLayer.WbdriverUtils;

public class Base_Test {

	static WbdriverUtils webdriver;
	
	
	public static void setUp(String drivername) 
	{
		DriverManager.getInstance().setDriver(drivername);
		webdriver=new WbdriverUtils();
		webdriver.get("https://www.facebook.com/login/?locale=en_GB");
		webdriver.maximize();
		webdriver.implicitlyWait(Duration.ofSeconds(30));
		webdriver.pageLoadTimeout(Duration.ofSeconds(20));
		
	}
	
	public void tearDown() 
	{
		webdriver.quit();
	}
	
}
