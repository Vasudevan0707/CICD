package Automation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Automation.AbstractComponents.AbstractComponent;

public class confirmationPage extends AbstractComponent {
	
	WebDriver driver;


	public  confirmationPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
	
    //String confirmMessage =  driver.findElement(By.cssSelector(".hero-primary")).getText().trim();
	@FindBy(css=".hero-primary")
	WebElement confirmationMessage;
	
	public String getConfirmatiomMessage() {
		return confirmationMessage.getText().trim();
		
	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
