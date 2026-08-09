package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import Utility.prodScrollUtility;
import Utility.prodWaitUtility;

public class ProductPage {

	WebDriver driver;
	prodWaitUtility wait;
	prodScrollUtility scroll;
	int count = - 1;
	ArrayList<Object> nameAndPriceList;
	
	public ProductPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new prodWaitUtility(driver);
		this.scroll = new prodScrollUtility(driver);
		this.nameAndPriceList = new ArrayList();
		
	}

	By productsPrice = By.xpath("//div[@class='inventory_item_price']");
	By sortprice = By.xpath("//select[@class='product_sort_container']");
	By products = By.xpath("//div[@class='inventory_item_description']");
	By productsName = By.xpath("//div[@class='inventory_item_name ']");
	By addToCartBtn = By.xpath("//div[@class='inventory_item_price']/following::button");

	public ArrayList getProductsPrice() {

		List<WebElement> priceList = wait.visibilityOfMultipleElement(productsPrice);

		ArrayList<Double> priceInNumber = new ArrayList();

		for (int i = 0; i < priceList.size(); i++) {
			String price = priceList.get(i).getText();
			String value = price.replace("$", "");
			Double doubleValue = Double.parseDouble(value);
			priceInNumber.add(doubleValue);
		}
		return priceInNumber;

	}
	//********Price as Double**********
	public double getPriceAsDouble(String price) {
		 
		String value = price.replace("$", "");
		Double priceAsDouble = Double.parseDouble(value);
		return priceAsDouble;
		
		
	}

	public ArrayList getSortPrice() {
		ArrayList<Double> sortPrices = new ArrayList();
		
		sortPrices = getProductsPrice();
		sortPrices.sort(null);
		return sortPrices;
	}

	public ArrayList low_to_high_price() {
		ArrayList<Double> afterSortingPrice = new ArrayList();

		WebElement priceDropDown = wait.clickWaitForElement(sortprice);
		Select sortingDropDown = new Select(priceDropDown);
		sortingDropDown.selectByVisibleText("Price (low to high)");
		afterSortingPrice = getProductsPrice();
		
		return afterSortingPrice;

	}

	public Integer countingAddedItems() {
		count += 1;
		return count;
	}
	
	
	public double getAddedItemPrice() {
		double totalPrice = 0;
		for(int i=0;i<nameAndPriceList.size();i++) {
			if(nameAndPriceList.get(i) 	instanceof Double) {
				totalPrice += (Double) nameAndPriceList.get(i); 
			}
		}
		return totalPrice;
	}
	
	
	
	

	// *********AddProductToCart**********
	public ArrayList addProductToCart(String name) {

		List<WebElement> listOfProducts = wait.visibilityOfMultipleElement(products);
		
		for (int i = 0; i < listOfProducts.size(); i++) {
			List<WebElement> names = listOfProducts.get(i).findElements(productsName);
			List<WebElement> price = listOfProducts.get(i).findElements(productsPrice);
			List<WebElement> cartBtn = listOfProducts.get(i).findElements(addToCartBtn);
			if (names.get(i).getText().contains(name)) {
				nameAndPriceList.add(names.get(i).getText());
				double selectedProductPrice=getPriceAsDouble(price.get(i).getText());
				//******AddPrice*****
				nameAndPriceList.add(selectedProductPrice);
				scroll.scrollToElment(cartBtn.get(i));
				scroll.clickOnElement(cartBtn.get(i));
				countingAddedItems();
				break;
			}

		}
		return nameAndPriceList;

	}

}
