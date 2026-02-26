package tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import pages.PIMPage;

public class LoginTest2 extends BaseTest {

	@Test
	public void logintest() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);
		test.info("Navigating to Login Page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Entering Username");
		loginpage.addUsername("Admin");
		test.info("Entering Password");
		loginpage.addPassword("admin12345");
		test.info("Clicking Login Button");
		loginpage.clickLoginButton();
		homepage.clickTimeLink();
		
	}
	@Test
	 public void logintest2() {
		 test.skip("Skiiping this test");
		 throw new SkipException("Skipping this test");
	 }
	@Test
	    public void logintest3() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);
		PIMPage pimpage = new PIMPage(page);
		test.info("Navigating to Login Page");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Entering Username");
		loginpage.addUsername("Admin");
		test.info("Entering Password");
		loginpage.addPassword("admin123");
		test.info("Clicking Login Button");
		loginpage.clickLoginButton();
		test.info("Clicking PIM link");
		pimpage.clickPIMlink();
		test.info("Clicking Add Button");
		pimpage.clickAddButton();
		test.info("Entering First Name");
		pimpage.addFname("Mahendra");
		test.info("Entering Middle Name");
		pimpage.addMname("Singh");
		test.info("Entering Last Name");
		pimpage.addLname("Dhoni");
		pimpage.clickSaveButton();
	    }
	}
        
