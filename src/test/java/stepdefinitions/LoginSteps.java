package stepdefinitions;

import pages.ProductsPage;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utilities.ConfigReader;
import utilities.DriverFactory;

public class LoginSteps {
	
	LoginPage loginPage;
	
	ProductsPage productsPage;
	
	@Given("User launches application")
	public void user_launches_application() {
		
	/*	DriverFactory.getDriver()
		.get("https://www.saucedemo.com");    */ //configproperties and config Reader
		
		ConfigReader config = new ConfigReader();
		DriverFactory.getDriver()
		.get(config.getProperty("url"));
		
		loginPage = new LoginPage(DriverFactory.getDriver());
		
		productsPage = new ProductsPage(DriverFactory.getDriver());
	}
	
	@When("User enters username {string}")
	public void user_enters_username(String username) {
		loginPage.enterUsername(username);
	}
	
	@When("User enters password {string}")
	public void user_enters_password(String password) {
		loginPage.enterPassword(password);
	}
	
	@When("User clicks login button")
    public void user_clicks_login_button() {

        loginPage.clickLogin();
    }
	
	
	@Then("User should see products page")
	public void user_should_see_products_page() {
		
	/*	String currentUrl = DriverFactory.getDriver().getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("inventory"));    */
		
		Assert.assertTrue(productsPage.isProductsPageDisplayed());   // Temporary for screenshot capture
		
	//	Assert.assertTrue(false);  // keep this temporary for screenshot capture
	}
	
	@Then("Login should fail")
	public void login_should_fail() {

	    String currentUrl = DriverFactory.getDriver().getCurrentUrl();

	    Assert.assertFalse(currentUrl.contains("inventory"));
	}

}
