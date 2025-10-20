package utilsLayer;

import org.openqa.selenium.WebElement;

import iHelper.IElement;

public class Element implements IElement {

	private Wait wait=new Wait();
	@Override
	public void sendKeys(WebElement wb, String value) {
		// TODO Auto-generated method stub
		wait.visibilityOf(wb).sendKeys(value);
	}

	@Override
	public void click(WebElement wb) {
		// TODO Auto-generated method stub
		wait.elementToBeClickable(wb).click();
	}

	@Override
	public void submit(WebElement wb) {
		// TODO Auto-generated method stub
		wait.elementToBeClickable(wb).submit();
	}

	@Override
	public String getText(WebElement wb) {
		// TODO Auto-generated method stub
		return wait.visibilityOf(wb).getText();
	}

	@Override
	public String getAttribute(WebElement wb, String key) {
		// TODO Auto-generated method stub
		return wait.visibilityOf(wb).getAttribute(key);
	}

	@Override
	public String getCssValue(WebElement wb) {
		// TODO Auto-generated method stub
		return wait.visibilityOf(wb).getCssValue("background-color");
	}

	@Override
	public void clear(WebElement wb) {
		// TODO Auto-generated method stub
		wait.visibilityOf(wb).clear();
	}

	@Override
	public boolean isDisplayed(WebElement wb) {
		// TODO Auto-generated method stub
		return wait.visibilityOf(wb).isDisplayed();
	}

	@Override
	public boolean isSelected(WebElement wb) {
		// TODO Auto-generated method stub
		return wait.visibilityOf(wb).isSelected();
	}

	@Override
	public boolean isEnabled(WebElement wb) {
		// TODO Auto-generated method stub
		return wait.visibilityOf(wb).isEnabled();
	}

}
