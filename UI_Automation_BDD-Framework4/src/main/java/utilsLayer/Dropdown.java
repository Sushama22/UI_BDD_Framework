package utilsLayer;

import java.util.List;

import org.openqa.selenium.WebElement;

import iHelper.IDropdown;

public class Dropdown implements IDropdown{

	private Wait wait=new Wait();
	
	public void selectValue(List<WebElement> listWb, String expectedValue) {
	
		for(WebElement value:wait.visibilityOfAllElements(listWb)) 
		{
			String actualValue= value.getText();
			if(actualValue.equals(expectedValue))
			{
				value.click();
				break;
			}
		}
		
	}

}
