package pages;

import com.microsoft.playwright.Page;

public class PIMPage {
	private final Page page;
	private final String addButton = "xpath=//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button";
	private final String fnameTextbox = "input[name = 'firstName']";
	private final String mnameTextbox = "input[name = 'middleName']";
	private final String lnameTextbox = "input[name = 'lastName']";
	private final String cancelButton ="xpath=//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[1]";
	private final String saveButton ="xpath=//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]";
	private final String pimLink = "xpath=//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a/span";
	
	public PIMPage(Page page) {
		this.page = page;
	}
	public void addFname(String fname) {
		 page.fill(fnameTextbox, fname);
    }
	public void addMname(String mname) {
		page.fill(mnameTextbox, mname);
	}
	public void addLname(String lname) {
		page.fill(lnameTextbox, lname);
	}
	public void clickCancelButton() {
		page.click(cancelButton);
	}
	public void clickSaveButton() {
		page.click(saveButton);
	}
	public void clickAddButton() {
		page.click(addButton);
	}
	public void clickPIMlink() {
		page.click(pimLink);
	}
	public void pimDetails(String fname,String mname, String lname) {
		page.fill(fnameTextbox,fname);
		page.fill(mnameTextbox, mname);
		page.fill(lnameTextbox, lname);
		page.click(cancelButton);
		page.click(saveButton);
		page.click(pimLink);
	}
}
