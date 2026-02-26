package pages;

import com.microsoft.playwright.Page;

public class HomePage {
	private final Page page;
	private final String timelink = "xpath=//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[4]/a/span";
	
    public HomePage(Page page) {
    	this.page = page;
    }
    public void clickTimeLink() {	
    	page.locator(timelink).click();
    }
    
}
