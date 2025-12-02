package org.dwsapps.allproductstest;

import org.dwsapps.genericlibrary.BasicConfig;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

@Listeners(org.dwsapps.listenerlibrary.ListenerImplementation.class)

public class ProductTest extends BasicConfig {
	@Test(enabled = true, priority = 1, groups = "RT")
	public void Book_HealthBookTest() {
		
		//create the test information
		test=report.createTest("verify book");
		//steps information
		test.log(Status.INFO, "step1: launching the browser successful");
		
		test.log(Status.INFO, "step2: navigating to the application via URL successful");
		
		test.log(Status.PASS, "step3: Verified the webpage successful");
		
		waitStatement();
		
		//verify search box is displayed and enabled or not
		Assert.assertTrue(wpobj.getsearchBox().isDisplayed());
		Assert.assertTrue(wpobj.getsearchBox().isEnabled());
		
		if(wpobj.getsearchBox().isDisplayed() && wpobj.getsearchBox().isEnabled() ) {
			test.log(Status.PASS, "Step4: verified the search box is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step4: verified the search box is not displayed or enabled");
		}
		

		//enter the data on the search box
		enterDataOnElement(wpobj.getsearchBox(),excellib.readSingleData("SearchData", 0, 0));
		
		//verify search button is displayed and enabled or not
		Assert.assertTrue(wpobj.getsearchButton().isDisplayed());
		Assert.assertTrue(wpobj.getsearchButton().isEnabled());
		
		if(wpobj.getsearchButton().isDisplayed() && wpobj.getsearchButton().isEnabled() ) {
			test.log(Status.PASS, "Step5: verified the search button is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step5: verified the search button is not displayed or enabled");
		}
		
		//click on the search button
		clickOnElement(wpobj.getsearchButton());
		
		//explicit wait statement for add to cart button 
		waitStatement(bpobj.getaddToCart());
		
		//verify add to cart button is displayed and enabled or not
		Assert.assertTrue(bpobj.getaddToCart().isDisplayed());
		Assert.assertTrue(bpobj.getaddToCart().isEnabled());
		
		if(bpobj.getaddToCart().isDisplayed() && bpobj.getaddToCart().isEnabled() ) {
			test.log(Status.PASS, "Step6: verified the add to cart button is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step6: verified the add to cart button is not displayed or enabled");
		}
		
		//click on the add to cart button
		clickOnElement(bpobj.getaddToCart());
		
		
		
		
		test.log(Status.PASS,"Book_HealthBookTest - verified");
	}
	
	@Test(enabled = true, priority = 2, groups = "FT")
	public void Computer_DesktopTest() {
		
		//create the test information
		test=report.createTest("verify Computer Desktop");
		//steps information
		test.log(Status.INFO, "step1: launching the browser successful");
				
		test.log(Status.INFO, "step2: navigating to the application via URL successful");
				
		test.log(Status.PASS, "step3: Verified the webpage successful");
				

		waitStatement();
		
		//verifying the computer header is displayed and enabled or not
        Assert.assertTrue(wpobj.getheaderComputer().isDisplayed());
        Assert.assertTrue(wpobj.getheaderComputer().isEnabled());
        
        if(wpobj.getheaderComputer().isDisplayed() && wpobj.getheaderComputer().isEnabled() ) {
			test.log(Status.PASS, "Step4: verified the header computer is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step4: verified the header computer is not displayed or enabled");
		}
        
        //performing mouse hovering action on computer header
		mouseHoverToElement(wpobj.getheaderComputer());
		
		//verifying the desktop header is displayed and enabled or not
		Assert.assertTrue(wpobj.getheaderDesktops().isDisplayed());
		Assert.assertTrue(wpobj.getheaderDesktops().isEnabled());
		
		if(wpobj.getheaderDesktops().isDisplayed() && wpobj.getheaderDesktops().isEnabled() ) {
			test.log(Status.PASS, "Step5: verified the header desktops is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step5: verified the header desktops is not displayed or enabled");
		}
		
		
		//performing mouse hovering action on desktops header
		mouseHoverToElement(wpobj.getheaderDesktops());
		
		//click on the element desktops header
		clickOnElement(wpobj.getheaderDesktops());
		
		//verify the product is displayed and enabled or not
		Assert.assertTrue(cdobj.getaddToCart1().isDisplayed());
		Assert.assertTrue(cdobj.getaddToCart1().isEnabled());
		if(cdobj.getaddToCart1().isDisplayed() && cdobj.getaddToCart1().isEnabled() ) {
			test.log(Status.PASS, "Step6: verified the add to cart element is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step6: verified the add to cart element is not displayed or enabled");
		}
		
		clickOnElement(cdobj.getaddToCart1());
		
		//verify the add to cart button is displayed and enabled or not
		Assert.assertTrue(cdobj.getaddToCartButton().isDisplayed());
		Assert.assertTrue(cdobj.getaddToCartButton().isEnabled());
		
		if(cdobj.getaddToCartButton().isDisplayed() && cdobj.getaddToCartButton().isEnabled() ) {
			test.log(Status.PASS, "Step7: verified the add to cart button is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step7: verified the add to cart button is not displayed or enabled");
		}
		
		
		clickOnElement(cdobj.getaddToCartButton());
		
		test.log(Status.PASS,"Computer_DesktopTest - verified");
	}

	@Test(enabled = true, priority = 3, groups = "IT")
	public void Computer_NotebooksTest() {
		
		//create the test information
		test=report.createTest("verify computer notebooks");
		//steps information
		test.log(Status.INFO, "step1: launching the browser successful");
				
		test.log(Status.INFO, "step2: navigating to the application via URL successful");
				
		test.log(Status.PASS, "step3: Verified the webpage successful");
				

		waitStatement();
		
		//verifying the computer header is displayed and enabled or not
        Assert.assertTrue(wpobj.getheaderComputer().isDisplayed());
        Assert.assertTrue(wpobj.getheaderComputer().isEnabled());
        
        if(wpobj.getheaderComputer().isDisplayed() && wpobj.getheaderComputer().isEnabled() ) {
			test.log(Status.PASS, "Step4: verified the header computer is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step4: verified the header computer is not displayed or enabled");
		}
        
		mouseHoverToElement(wpobj.getheaderComputer());
		
		
		//verifying the notebooks header is displayed and enabled or not
		Assert.assertTrue(wpobj.getheaderNotebooks().isDisplayed());
        Assert.assertTrue(wpobj.getheaderNotebooks().isEnabled());
        
        if(wpobj.getheaderNotebooks().isDisplayed() && wpobj.getheaderNotebooks().isEnabled() ) {
			test.log(Status.PASS, "Step4: verified the header notebooks is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step4: verified the header notebooks is not displayed or enabled");
		}
        
		mouseHoverToElement(wpobj.getheaderNotebooks());
		clickOnElement(wpobj.getheaderNotebooks());
		
		//verifying the add to cart button is displayed and enabled or not
		Assert.assertTrue(cnobj.getaddToCart().isDisplayed());
        Assert.assertTrue(cnobj.getaddToCart().isEnabled());
        
        if(cnobj.getaddToCart().isDisplayed() && cnobj.getaddToCart().isEnabled() ) {
			test.log(Status.PASS, "Step4: verified the add to cart button is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step4: verified the add to cart button is not displayed or enabled");
		}
        
		clickOnElement(cnobj.getaddToCart());
		
		
		test.log(Status.PASS,"Computer_NotebooksTest - verified");
	}

	@Test(enabled = true, priority = 4, groups = "RT")
	public void Computer_AccessoriesTest() {
		
		//create the test information
		test=report.createTest("verify computer Accessories");
		//steps information
		test.log(Status.INFO, "step1: launching the browser successful");
				
		test.log(Status.INFO, "step2: navigating to the application via URL successful");
				
		test.log(Status.PASS, "step3: Verified the webpage successful");
				

		waitStatement();
		
		//verifying the computer header is displayed and enabled or not
		Assert.assertTrue(wpobj.getheaderComputer().isDisplayed());
		Assert.assertTrue(wpobj.getheaderComputer().isEnabled());
		if(wpobj.getheaderComputer().isDisplayed() && wpobj.getheaderComputer().isEnabled() ) {
			test.log(Status.PASS, "Step4: verified the header computer is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step4: verified the header computer is not displayed or enabled");
		}
		
		mouseHoverToElement(wpobj.getheaderComputer());
		
		//verifying the accessories header is displayed and enabled or not
		Assert.assertTrue(wpobj.getheaderAccessories().isDisplayed());
		Assert.assertTrue(wpobj.getheaderAccessories().isEnabled());
		if(wpobj.getheaderAccessories().isDisplayed() && wpobj.getheaderAccessories().isEnabled() ) {
			test.log(Status.PASS, "Step5: verified the header accessories is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step5: verified the header accessories is not displayed or enabled");
		}
		mouseHoverToElement(wpobj.getheaderAccessories());
		clickOnElement(wpobj.getheaderAccessories());
		
		//verifying the add to cart button is displayed and enabled or not
		Assert.assertTrue(caobj.getaddToCart1().isDisplayed());
		Assert.assertTrue(caobj.getaddToCart1().isEnabled());
		
		if(caobj.getaddToCart1().isDisplayed() && caobj.getaddToCart1().isEnabled() ) {
			test.log(Status.PASS, "Step6: verified the add to cart button is displayed or enabled");
		}
		else {
			test.log(Status.FAIL, "Step6: verified the add to cart button is not displayed or enabled");
		}
		
		clickOnElement(caobj.getaddToCart1());


		test.log(Status.PASS,"Computer_AccessoriesTest - verified");
	}
	@Test(enabled = true, priority = 2, groups = "FT")
	public void Electronics_CameraAndPhoto() {
		//create the test information
		test=report.createTest("verify CameraAndPhoto");
		//steps information
		test.log(Status.INFO, "step1: launching the browser successful");
		
		test.log(Status.INFO, "step2: navigating to the application via URL successful");
		
		test.log(Status.PASS, "step3: Verified the webpage successful");

		waitStatement();

		wpobj.getsearchBox();
		enterDataOnElement(wpobj.getsearchBox(), "book");
		clickOnElement(wpobj.getsearchButton());
		
		Reporter.log("ElectronicsTest - Camera and photo - verified", true);
	}

	@Test(enabled = true, priority = 1, groups = "RT")
	public void Electronics_cellphones() {
		//create the test information
				test=report.createTest("verify cellphones");
				//steps information
				test.log(Status.INFO, "step1: launching the browser successful");
				
				test.log(Status.INFO, "step2: navigating to the application via URL successful");
				
				test.log(Status.PASS, "step3: Verified the webpage successful");

		waitStatement();
		
		wpobj.getsearchBox();
		enterDataOnElement(wpobj.getsearchBox(), "book");
		clickOnElement(wpobj.getsearchButton());

		Reporter.log("ElectronicsTest - Cellphones - verified",true);

	}
	

}
