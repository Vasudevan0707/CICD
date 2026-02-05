package Automation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Automation.AbstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent{
	WebDriver driver;
	public  CheckOutPage (WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
	// country.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"india").build().perform();
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement country;
	//driver.findElement(By.xpath("//button[@class='ta-item list-group-item ng-star-inserted'][2]")).click();
	@FindBy(xpath="//button[@class='ta-item list-group-item ng-star-inserted'][2]")
	WebElement SelectedCountry;
	
	//driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted"));
	@FindBy(css=".btnn.action__submit.ng-star-inserted")
	WebElement placeOrder;
	
	By results = By.xpath("//button[@class='ta-item list-group-item ng-star-inserted'][2]");
	public void SelectCountry(String countryName) {
		Actions a = new Actions(driver);
	    a.sendKeys(country,countryName).build().perform();
	    //Thread.sleep(1000);
	    waitForElementToAppear(By.xpath("//button[@class='ta-item list-group-item ng-star-inserted'][2]"));
	    SelectedCountry.click();
	}
	public confirmationPage submitOrder() {
		placeOrder.click();
		return new confirmationPage(driver);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
