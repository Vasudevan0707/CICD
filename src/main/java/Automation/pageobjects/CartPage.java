package Automation.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Automation.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	WebDriver driver;


	public  CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
	//List<WebElement> cartproducts=driver.findElements(By.cssSelector(".cartSection h3"));
	@FindBy(css=".cartSection h3")
	List<WebElement>cartproducts;
	
	// WebElement checkout =driver.findElement(By.cssSelector(".totalRow button"));
	@FindBy(css=".totalRow button")
	WebElement checkOutElement;
	
	public Boolean verifyProductDisplay(String productName) {
		 Boolean match =cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));
		 return match;
	
	}
	public CheckOutPage goToCheckOut() {
		checkOutElement.click();
		return new CheckOutPage(driver);
	}
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
