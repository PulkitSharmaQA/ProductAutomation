package Test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import Config.ConfigReader;
import Pages.LoginPage;
import Pages.ProductPage;

public class ProductTest extends Base {
	ConfigReader reader = new ConfigReader();

	@Test(groups = { "sanity", "regression" })
	public void price_low_to_high() throws IOException {
		reader.readConfig();
		ProductPage product = new ProductPage(driver);
		LoginPage login = new LoginPage(driver);
		login.login(reader.getUserName(), reader.getPassword());
		Assert.assertEquals(product.getSortPrice(), product.low_to_high_price());
	}

	@Test(groups = { "smoke", "regression" })
	public void addProductToCart() throws IOException {
		reader.readConfig();
		LoginPage login = new LoginPage(driver);
		ProductPage product = new ProductPage(driver);
		login.login(reader.getUserName(), reader.getPassword());
		product.addProductToCart("Sauce Labs Backpack");
		product.addProductToCart("Sauce Labs Fleece Jacket");
		product.addProductToCart("Sauce Labs Onesie");
		Assert.assertEquals(3, product.countingAddedItems());

	}

}
