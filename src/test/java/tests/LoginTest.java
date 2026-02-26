package tests;

import java.util.regex.Pattern;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;

public class LoginTest extends BaseTest {

	  @Test
	  public void test() {
	    page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).dblclick();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("admin");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).press("Tab");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
	    page.getByText("0h 0m Today").click();
	    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Performance")).click();
	    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("PIM")).dblclick();
	    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Time")).click();
	    page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Employee Name$"))).nth(2).click();
	    page.locator(".oxd-autocomplete-text-input").dblclick();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Type for hints...")).fill("Kite Nen Mine");
	    page.locator("form").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("View")).dblclick();
	    page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("Adeniyi Adedamola 2026-26-01")).getByRole(AriaRole.BUTTON).dblclick();
	    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Admin")).click();
	    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Dashboard")).click();
//	    assertThat(page.getByLabel("Sidepanel").getByRole(AriaRole.LIST)).containsText("Leave");
//	    assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Leave"))).isVisible();
// 	    assertThat(page.getByLabel("Sidepanel").getByRole(AriaRole.LIST)).containsText("Leave");
	    }
	  }
	
