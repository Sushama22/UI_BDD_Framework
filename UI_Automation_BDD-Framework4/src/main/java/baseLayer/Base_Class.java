package baseLayer;

import org.openqa.selenium.WebDriver;

import utilsLayer.DriverManager;
import utilsLayer.Element;
import utilsLayer.WbdriverUtils;

public class Base_Class {

	protected  WebDriver driver;
	protected Element element;
	protected WbdriverUtils driverUtil;
	
	public Base_Class()
	{
		driver=DriverManager.getInstance().getDriver();
		element=new Element();
		driverUtil=new WbdriverUtils();
	}
	
	
	
}
