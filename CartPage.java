
package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    private By itemName = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        System.out.println("Cart Page initialized successfully!");
    }

    public String getCartItemName() {
        String name = driver.findElement(itemName).getText();

        System.out.println("Product found in cart: " + name);
        return name;
    }

    public void clickCheckout() {
        System.out.println("Clicking checkout button...");
        driver.findElement(checkoutButton).click();

        System.out.println("Checkout button clicked successfully!");
    }
}
