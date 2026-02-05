package Automation.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Automation.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
	WebDriver driver;


	public  ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
	
	//PageFactory
	
	//List<WebElement>products = driver.findElements(By.cssSelector(".mb-3"));
	//wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	@FindBy(css=".mb-3")
	List<WebElement>products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	// The waitElements expecting a argument which is in By type so we stored in a variable and passed
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	
	public List<WebElement> getProductList() {
		 waitForElementToAppear(productsBy);
		 return products;
	}
	
	public WebElement getProductByName(String productName ) {
		WebElement prod =getProductList().stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	public void addToCart(String productName) throws InterruptedException {
		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();
		// waiting for toast message to appear and we are already have a method for wait and using that by passing arguments  and for that arguments we have created a variable above using *By ToastMessage as variable name 
		waitForElementToAppear(toastMessage);
		// waiting for toast message to Disappear and we are already have a method for wait and using that by passing arguments  and for that arguments we have created a page factory with name SPINNER as variable name 
		waitForElementToDisAppear(spinner);
		
		
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
