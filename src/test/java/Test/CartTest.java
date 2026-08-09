package Test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import Config.ConfigReader;
import Pages.CartPage;
import Pages.LoginPage;
import Pages.ProductPage;

public class CartTest extends Base {
	
	ConfigReader reader = new ConfigReader();
	
	@Test(groups = {"smoke","regression"})
	public void countItemsInCart() throws IOException {
		reader.readConfig();
		CartPage cart = new CartPage(driver);
		ProductPage product = new ProductPage(driver);
		LoginPage login = new LoginPage(driver);
		
		login.login(reader.getUserName(), reader.getPassword());
		product.addProductToCart("Sauce Labs Backpack");
		product.addProductToCart("Sauce Labs Bolt T-Shirt");
		product.addProductToCart("Sauce Labs Bike Light");
		cart.enterCart();
		Assert.assertEquals(cart.cartProductCount(),product.countingAddedItems());
		
	}		
	@Test(groups = {"sanity","regression"})
	public void addAndRemoveItemInCart() throws IOException {
		reader.readConfig();
		CartPage cart = new CartPage(driver);
		ProductPage product = new ProductPage(driver);
		LoginPage login = new LoginPage(driver);
		
		login.login(reader.getUserName(), reader.getPassword());
		product.addProductToCart("Sauce Labs Backpack");
		product.addProductToCart("Sauce Labs Fleece Jacket");
		product.addProductToCart("Sauce Labs Onesie");
		cart.enterCart();
		cart.removeProduct("Sauce Labs Backpack");

		Assert.assertEquals( cart.cartProductCount(), product.countingAddedItems() - cart.countingRemovedItems());
		
	}
	
}
