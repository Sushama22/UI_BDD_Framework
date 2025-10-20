package utilsLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverManager {

	
	private static ThreadLocal<WebDriver> td=new ThreadLocal<WebDriver>();
	
	private DriverManager()
	{
		
	}
	
	public static DriverManager getInstance() 
	{
		return new DriverManager();
		
	}
	
	public void setDriver(String drivername) 
	{
		WebDriver driver=null;
		ChromeOptions opt;
		
		if(drivername.equals("Chrome")) 
		{
			driver=new ChromeDriver();
			
		}
		
		else if(drivername.equals("Edge")) 
		{
			System.setProperty("webdriver.edge.driver","D:\\Eclips-workspac-selenium-project\\UI_Automation_BDD-Framework4\\AllWebdrivers\\msedgedriver.exe");
			driver=new EdgeDriver();
		}
		else if(drivername.equals("incognito")) 
		{
		opt=new ChromeOptions();
		opt.addArguments("--incognito");
		driver=new ChromeDriver(opt);
		}
		
		else if(drivername.equals("headless")) 
		{
		opt=new ChromeOptions();
		opt.addArguments("--headless");
		driver=new ChromeDriver(opt);
		}
		else if(drivername.equals("disable-notifications")) 
		{
		opt=new ChromeOptions();
		opt.addArguments("--disable-notifications");
		driver=new ChromeDriver(opt);
		}
		else 
		{
			throw new IllegalArgumentException("driver name is inavlid"+drivername);
		}
		
		td.set(driver);
		
	}
	
	public WebDriver getDriver() 
	{
		return td.get();
		
	}
}
