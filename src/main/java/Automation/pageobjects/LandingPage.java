package Automation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Automation.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	WebDriver driver;


	public  LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
	
	//WebElement userId = driver.findElement(By.cssSelector("#userEmail"));
	//PageFactory
	
	@FindBy(css="#userEmail")
	WebElement userId;
	
	//WebElement userPassword = driver.findElement(By.cssSelector("#userPassword"));
	@FindBy(css="#userPassword")
	WebElement userPassword;
	
	//WebElement loginButtonClick = driver.findElement(By.cssSelector("#login"));
	@FindBy(css="#login")
	WebElement loginButton;
	
	
	
	public ProductCatalogue loginApplication(String email , String password) {
		userId.sendKeys(email);
		userPassword.sendKeys(password);
		loginButton.click();
		ProductCatalogue productCatalogue= new ProductCatalogue(driver);
		return productCatalogue;
	}
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/");
	}

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
