package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utility.prodScrollUtility;
import Utility.prodWaitUtility;

public class CartPage    {

	WebDriver driver;
	prodWaitUtility wait ;
	prodScrollUtility scroll;
	ProductPage product;
	int counter = - 1;
	
	public CartPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new prodWaitUtility(driver);
		this.scroll = new prodScrollUtility(driver);
		this.product = new ProductPage(driver);
	}
	
	By cartItems = By.xpath("//div[@class='cart_item_label']");
	By cartBtn = By.xpath("//a[@class='shopping_cart_link']");
	By CartItems = By.xpath("//div[@class='cart_item_label']");
	By removeBtn = By.xpath("//div[@class='inventory_item_price']/following-sibling::button");
	By cartProductsName = By.xpath("//div[@class='inventory_item_name']");
	
	public void enterCart() {
		
		WebElement btn =wait.visibilityWaitForElement(cartBtn);
		scroll.scrollToElment(btn);
		wait.visibilityWaitForElement(cartBtn);
		scroll.clickOnElement(btn);
	}
	public Integer cartProductCount() {
		
		List<WebElement>productCount=wait.visibilityOfMultipleElement(cartItems);
		int count = 0;
		for(int i=0;i<productCount.size();i++) {
			count+=1;
		}
		return count ;
	}
	
	//**********countRemoveItems**********
	public Integer countingRemovedItems() {
		counter += 1;
		return counter;
	}
	public void removeProduct(String name) {
		List<WebElement> listOfCartItems = wait.visibilityOfMultipleElement(CartItems);
		
		for (int i = 0; i < listOfCartItems.size(); i++) {
			List<WebElement> itemNames = listOfCartItems.get(i).findElements(cartProductsName);
			List<WebElement> itemRemoveBtn = listOfCartItems.get(i).findElements(removeBtn);
			if(itemNames.get(i).getText().contains(name)) {
				itemRemoveBtn.get(i).click();
				countingRemovedItems();
				break;
			}
			
			
			
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
