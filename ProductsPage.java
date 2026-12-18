
package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {
    private WebDriver driver;

    private By pageTitle = By.className("title");
    private By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        System.out.println("Products Page initialized successfully!");
    }

    public String getPageTitle() {
        String title = driver.findElement(pageTitle).getText();
        System.out.println("Products Page Title: " + title);
        return title;
    }

    public void addBackpackToCart() {
        System.out.println("Adding Sauce Labs Backpack to cart...");
        driver.findElement(addBackpackButton).click();
        System.out.println("Product added to cart successfully!");
    }

    public void openCart() {
        System.out.println("Opening shopping cart...");
        driver.findElement(cartIcon).click();
        System.out.println("Shopping cart opened successfully!");
    }
}
