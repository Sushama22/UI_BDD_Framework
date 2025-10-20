package iHelper;

import org.openqa.selenium.WebElement;

public interface IElement {

	void sendKeys(WebElement wb,String value);
	void click(WebElement wb);
	void submit(WebElement wb);
	
	String getText(WebElement wb);
	String getAttribute(WebElement wb,String key);
	String getCssValue(WebElement wb);
	
	void clear(WebElement wb);
	boolean isDisplayed(WebElement wb);
	boolean isSelected(WebElement wb);
	boolean isEnabled(WebElement wb);
	
	
}
