package Automation;



import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.reporters.jq.Main;

import Automation.pageobjects.CartPage;
import Automation.pageobjects.CheckOutPage;
import Automation.pageobjects.LandingPage;
import Automation.pageobjects.ProductCatalogue;
import Automation.pageobjects.confirmationPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrder {

	public static void main(String[] args) throws InterruptedException {
		
		String productName="ADIDAS ORIGINAL";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.manage().window().maximize();
	
		
	    // On landing page we are login using the email and password
		LandingPage landingPage = new LandingPage (driver);
		//the launching url is in the goTo method 
		landingPage.goTo();
		ProductCatalogue productCatalogue=landingPage.loginApplication("vasu1234567@gmail.com", "Vasu@123");
		
		// waiting for elements to appear and selecting the product which matches the string we passed 
		
		List<WebElement>products=productCatalogue.getProductList();
		// Adding the product to cart by filtering  and matched with the string which we given as product name to add in cart
		productCatalogue.addToCart(productName);
		//Openig cart
		//checking the products added  are in cart and going to cart page 
		CartPage cartpage=productCatalogue.goToCartPage();
		
		Boolean match =	cartpage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
	    //Clicking checkout button
	    Thread.sleep(2000);
		CheckOutPage checkoutpage =cartpage.goToCheckOut();
	    
	    //Selecting the country in check out 
		checkoutpage.SelectCountry("india");
	    
	    Thread.sleep(1000);
	 
	    //clicking placeorder 
		confirmationPage confirmationpage=checkoutpage.submitOrder();
		String confirmMessage= confirmationpage.getConfirmatiomMessage();
	    //confirm mesage grab text
	    
	    Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	    driver.quit();
	 
	    
	    
	     
		 
	}	

	}




		
		
		

	


