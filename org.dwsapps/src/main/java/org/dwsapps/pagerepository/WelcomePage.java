package org.dwsapps.pagerepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {

	@FindBy(partialLinkText = "Log")
	//Identify and Declare Securely
	private WebElement loginlink;
	
	@FindBy(xpath = "//a[text() = 'Register']")
	private WebElement registerlink;
	
	@FindBy(xpath = "//a[@href = '/logout']")
	private WebElement logoutlink;
	
	@FindBy(xpath = "//input[@id='small-searchterms']")
	private WebElement searchBox;
	
	@FindBy(xpath = "//input[@value='Search']")
	private WebElement searchButton;
	
	@FindBy(xpath="(//a[contains(text(),'Computers')])[1]")
	private WebElement headerComputer;
	
	@FindBy(xpath = "(//a[contains(text(),'Desktops')])[1]")
	private WebElement headerDesktops;
	
	@FindBy(xpath = "(//a[contains(text(),'Notebooks')])[1]")
	private WebElement headerNotebooks;
	
	@FindBy(xpath="(//a[contains(text(),'Accessories')])[1]")
	private WebElement headerAccessories;
	
	//Initialization via constructor
	public WelcomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//Utilization via getters
	public WebElement getloginlink() {
		
		return loginlink;
	}
	
	public WebElement getregisterlink() {
		
		return registerlink;
	}
	
	public WebElement getlogoutlink() {
		
		return logoutlink;
	}
	
	public WebElement getsearchBox() {
		return searchBox;
	}
	
	public WebElement getsearchButton() {
		return searchButton;
	}
	
	public WebElement getheaderComputer() {
		return headerComputer;
	}
	
	public WebElement getheaderDesktops() {
		return headerDesktops;
	}
	
	public WebElement getheaderNotebooks() {
		return headerNotebooks;
	}
	
	public WebElement getheaderAccessories() {
		return headerAccessories;
	}
}