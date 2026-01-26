package Stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import POM.Loginpage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Loginsteps {
	
	WebDriver driver;
	Loginpage lp;
	
	@Given("user should access application url as {string}")
	public void user_should_access_application_url_as(String url) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		lp = new Loginpage(driver);
		driver.get(url);
		Thread.sleep(2000);
	    
	}

	@When("user should enter Username as {string} and Password as {string}")
	public void user_should_enter_username_as_and_password_as(String Uname, String Upassword) throws InterruptedException {
		
		lp.username(Uname);
		lp.Password(Upassword);
		Thread.sleep(2000);
	    
	}

	@Then("user should click on login button")
	public void user_should_click_on_login_button() throws InterruptedException {
		lp.loginbutton();
		Thread.sleep(2000);
	    
	}

	@And("user should verify the homepage title as {string}")
	public void user_should_verify_the_homepage_title_as(String title) throws InterruptedException {
		
		if(driver.getPageSource().contains(title)) {
			Assert.assertTrue(true);
		}
		else {
			Assert.assertTrue(false);
		}
		Thread.sleep(2000);
	}
	
	
	@Then("user should click on Sauce Labs Bike Light item")
	public void user_should_click_on_sauce_labs_bike_light_item() throws InterruptedException {
		
		lp.BikeLight();
		Thread.sleep(2000);
	}

	@Then("user should click on add to cart button")
	public void user_should_click_on_add_to_cart_button() throws InterruptedException {
		
		lp.AddtoCart();
		Thread.sleep(2000);
	    
	}

	@Then("user should click on cart option")
	public void user_should_click_on_cart_option() throws InterruptedException {
		
		lp.GotoCart();
		Thread.sleep(2000);
	}

	@Then("user should click on checkout button")
	public void user_should_click_on_checkout_button() throws InterruptedException {
		
		lp.Checkout();
		Thread.sleep(2000);
	    
	}
	
	@Then("user should enter firstname as {string},lastname as {string}& zipcode as {string}")
	public void user_should_enter_firstname_as_lastname_as_zipcode_as(String fname, String lname, String postalcode) throws InterruptedException {
		
		lp.Firstname(fname);
		lp.Lastname(lname);
		lp.zipcode(postalcode);
		Thread.sleep(2000);
			    
	}

	@Then("user should click on continue button")
	public void user_should_click_on_continue_button() throws InterruptedException {
		
		lp.Continue();
		Thread.sleep(2000);
	    
	}

	@Then("user should click on finish button")
	public void user_should_click_on_finish_button() throws InterruptedException {
		
		lp.Finish();
		Thread.sleep(2000);
	    
	}

	@Then("user should verify the order message as {string}")
	public void user_should_verify_the_order_message_as(String ordermessage) throws InterruptedException {
		
		if(driver.getPageSource().contains(ordermessage)) {
			
			Assert.assertTrue(true);
		}
		else {
			Assert.assertTrue(false);
		}
		Thread.sleep(2000);
		driver.quit();
	    		
	}

}










