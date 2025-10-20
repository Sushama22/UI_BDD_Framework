package iHelper;

import java.time.Duration;

public interface IWebDriver {

	
	void get(String url);
	String getTitle();
	String getCurrentUrl();
	
	void to(String url);
	void forward();
	void back();
	void refresh();
	
	void implicitlyWait(Duration d);
	void pageLoadTimeout(Duration d);
	 void maximize();
	 void minimize();
	 void fullscreen(); 
	 void quit();
	 void close();
	 void deleteAllCookies();
}
