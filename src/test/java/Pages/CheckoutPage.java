package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utility.prodScrollUtility;
import Utility.prodWaitUtility;

public class CheckoutPage {
	
	WebDriver driver;
	prodWaitUtility wait ;
	prodScrollUtility scroll;
	ProductPage product;
	int counter = - 1;
	
	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new prodWaitUtility(driver);
		this.scroll = new prodScrollUtility(driver);
		this.product = new ProductPage(driver);
	}
	
	
	
	By checkoutBtn = By.id("checkout");
	By firstName = By.id("first-name");
	By lastName = By.id("last-name");
	By postalCode = By.id("postal-code");
	By cancelBtn = By.id("cancel");
	By continueBtn = By.id("continue");
	By checkoutItems = By.xpath("//div[@class='cart_item']");
	By checkOutNames = By.xpath("//div[@class='inventory_item_name']");
	By checkOutPrice = By.xpath("//div[@class='inventory_item_price']");
	By itemTotal = By.xpath("//div[@class='summary_subtotal_label']");
	
	
	
	public void enterCheckoutPage() {
		WebElement enterToCheckout = wait.clickWaitForElement(checkoutBtn);
		scroll.scrollToElment(enterToCheckout);
		scroll.clickOnElement(enterToCheckout);
	}
	
	public String checkOutFrom() {
		WebElement fname =wait.clickWaitForElement(firstName);
		fname.click();
		fname.sendKeys("Pulkit");
		
		WebElement lname =wait.clickWaitForElement(lastName);
		lname.click();
		lname.sendKeys("Sharma");
		
		WebElement postalcode =wait.clickWaitForElement(postalCode);
		postalcode.click();
		postalcode.sendKeys("3445678");
		
		wait.visibilityWaitForElement(continueBtn).click();
		
		String checkoutUrl = driver.getCurrentUrl();
		
		return checkoutUrl;
		
	}
	
	public String checkOutPageUrl() {
		
		String checkoutPageUrl = driver.getCurrentUrl();
		
		return checkoutPageUrl;
	}
	
	public ArrayList checkOutItems() {
		ArrayList<Object> checkoutNameAndPrice = new ArrayList();
		
		List<WebElement> nameAndPrice = wait.visibilityOfMultipleElement(checkoutItems);
		for(int i=0;i<nameAndPrice.size();i++) {
			List<WebElement> checkoutNames = nameAndPrice.get(i).findElements(checkOutNames);
			List<WebElement> checkoutPrice = nameAndPrice.get(i).findElements(checkOutPrice);
			checkoutNameAndPrice.add(checkoutNames.get(i).getText());
			
			double productPrice=product.getPriceAsDouble(checkoutPrice.get(i).getText());
			checkoutNameAndPrice.add(productPrice);
			System.out.println(checkoutNameAndPrice +" "+ "checkout");
			
		}
		return checkoutNameAndPrice;
	}
	
	public double totalPrice() {
		String itemPrice=driver.findElement(itemTotal).getText();
		String value = itemPrice.replace("Item total: $", "");
		Double priceAsDouble = Double.parseDouble(value);
		return priceAsDouble;
	}

	
	
	
}
