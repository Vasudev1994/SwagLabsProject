package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	
	WebDriver driver;
	
	public Loginpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	@FindBy(id="user-name")
	WebElement txtusername;
	
	@FindBy(id="password")
	WebElement txtpassword;
	
	@FindBy(id="login-button")
	WebElement button;
	
	@FindBy(xpath="//div[normalize-space()=\"Sauce Labs Bike Light\"]")
	WebElement BikeLightitem;
	
	@FindBy(xpath="//button[normalize-space()=\"Add to cart\"]")
	WebElement addtocartbutton;
	
	@FindBy(xpath="//div[@id=\"shopping_cart_container\"]")
	WebElement cartoption;
	
	@FindBy(id="checkout")
	WebElement checkoutbutton;
	
	@FindBy(id="first-name")
	WebElement txtfirstname;
	
	@FindBy(id="last-name")
	WebElement txtlastname;
	
	@FindBy(id="postal-code")
	WebElement txtpostalcode;
	
	@FindBy(id="continue")
	WebElement contbutton;
	
	@FindBy(id="finish")
	WebElement finbutton;
	
	
	
	
	public void username(String name) {
		txtusername.sendKeys(name);
	}
	
	public void Password(String password) {
		txtpassword.sendKeys(password);
	}
	
	public void loginbutton() {
		button.click();
	}
	
	public void BikeLight() {
		
		BikeLightitem.click();
	}
	
	public void AddtoCart() {
		addtocartbutton.click();
		
	}
	
	public void GotoCart() {
		cartoption.click();
	}
	
	public void Checkout() {
		checkoutbutton.click();
		
	}
	
	public void Firstname(String fname) {
		
		txtfirstname.sendKeys(fname);
	}
	
	public void Lastname(String lname) {
		
		txtlastname.sendKeys(lname);
	}
	
	public void zipcode(String Postalcode) {
		
		txtpostalcode.sendKeys(Postalcode);
	}
	
	public void Continue() {
		
		contbutton.click();
	}
	
	public void Finish() {
		finbutton.click();
	}
		
}
