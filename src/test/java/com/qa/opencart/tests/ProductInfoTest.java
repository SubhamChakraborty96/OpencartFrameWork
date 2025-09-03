package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class ProductInfoTest extends BaseTest{
	
	//BT(chrome+url) --> BC(login) --> @Test
	
	@BeforeClass
	public void prodInfoSetup() {
		accPage = loginPage.doLogin("march2024@open.com", "Selenium@12345");
	}	
	
	@Test
	public void productHeaderTest() {
		searchResultsPage = accPage.doSearch("macbook");
		productInfoPage = searchResultsPage.selectProduct("MacBook Pro");
		String actHeader = productInfoPage.getProductHeader();
		Assert.assertEquals(actHeader, "MacBook Pro");
	}

	
	@Test
	public void productImagesCountTest() {
		searchResultsPage = accPage.doSearch("samsung");
		productInfoPage = searchResultsPage.selectProduct("Samsung SyncMaster 941BW");
		int actImagesCount = productInfoPage.getProductImages();
		Assert.assertEquals(actImagesCount, 1);
	}
	
	
	

}
