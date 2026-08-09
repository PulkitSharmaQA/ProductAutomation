package Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import Config.ConfigReader;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.LoginPage;
import Pages.ProductPage;

public class CheckoutTest extends Base {
	
	ConfigReader reader = new ConfigReader();
	@Test(groups = {"smoke","regression"})
	public void CheckoutFlow() throws IOException {
		reader.readConfig();
		
		CartPage cart = new CartPage(driver);
		ProductPage product = new ProductPage(driver);
		LoginPage login = new LoginPage(driver);
		CheckoutPage checkout = new CheckoutPage(driver);
		
		login.login(reader.getUserName(), reader.getPassword());
		product.addProductToCart("Sauce Labs Backpack");
		product.addProductToCart("Sauce Labs Fleece Jacket");
		ArrayList productPrice = product.addProductToCart("Sauce Labs Onesie");
		cart.enterCart();
		Assert.assertEquals(cart.cartProductCount(), product.countingAddedItems());
		checkout.enterCheckoutPage();
		Assert.assertEquals(checkout.checkOutFrom(), checkout.checkOutPageUrl());
		Assert.assertEquals(checkout.checkOutItems(),productPrice);
		Assert.assertEquals(checkout.totalPrice(),product.getAddedItemPrice());
		
	
	}

}
