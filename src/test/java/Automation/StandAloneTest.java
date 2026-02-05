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

import Automation.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		
		String productName="ADIDAS ORIGINAL";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/");
	
		LandingPage landingPage = new LandingPage (driver);
		WebElement userId = driver.findElement(By.cssSelector("#userEmail"));
	    userId.sendKeys("vasu1234567@gmail.com");
////		//Usr password
		WebElement userPassword = driver.findElement(By.cssSelector("#userPassword"));
		userPassword.sendKeys("Vasu@123");
////		//Cliking Login
	    WebElement loginButtonClick = driver.findElement(By.cssSelector("#login"));
		loginButtonClick.click();
		
		WebDriverWait wait = new WebDriverWait(driver,5);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement>products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod =products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click(); 
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		//Openig cart
		//checking the products added  are in cart
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

		List<WebElement> cartproducts=driver.findElements(By.cssSelector(".cartSection h3"));
	    Boolean match =	cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));
	    Assert.assertTrue(match);
	    //Clicking checkout button
	    Thread.sleep(2000);
	    WebElement checkout =driver.findElement(By.cssSelector(".totalRow button"));
	    checkout.click();
	    
	    //Selecting the country in check out 
	    Actions country = new Actions(driver);
	    country.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"india").build().perform();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='ta-item list-group-item ng-star-inserted'][2]")));
	    driver.findElement(By.xpath("//button[@class='ta-item list-group-item ng-star-inserted'][2]")).click();
	    //clicking placeorder 
	    WebElement placeOrder= driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted"));
	    placeOrder.click();
	    //confirm mesage grab text
	    Thread.sleep(2000);
	    String confirmMessage =  driver.findElement(By.cssSelector(".hero-primary")).getText().trim();
	    Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	    driver.quit();
	 
	    
	    
	     
		 
	}	

	}




		
		
		

	


