package iHelper;

import java.util.List;

import org.openqa.selenium.WebElement;

public interface IDropdown {
 void selectValue(List<WebElement> listWb , String expectedValue);
}
