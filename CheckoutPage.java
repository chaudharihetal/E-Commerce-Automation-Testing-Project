
package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    private WebDriver driver;

    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By confirmationHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        System.out.println("Checkout Page initialized successfully!");
    }

    public void enterShippingDetails(String firstName, String lastName, String zip) {

        System.out.println("Entering first name...");
        driver.findElement(firstNameField).sendKeys(firstName);

        System.out.println("Entering last name...");
        driver.findElement(lastNameField).sendKeys(lastName);

        System.out.println("Entering postal code...");
        driver.findElement(postalCodeField).sendKeys(zip);

        System.out.println("Clicking continue button...");
        driver.findElement(continueButton).click();

        System.out.println("Shipping details submitted successfully!");
    }

    public void finishOrder() {
        System.out.println("Clicking finish button...");
        driver.findElement(finishButton).click();

        System.out.println("Order completed!");
    }

    public String getOrderConfirmationText() {
        String confirmation = driver.findElement(confirmationHeader).getText();

        System.out.println("Order Confirmation: " + confirmation);

        return confirmation;
    }
}
