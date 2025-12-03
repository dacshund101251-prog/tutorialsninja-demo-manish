package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage extends Utility {

    // Constructor
    public ShoppingCartPage() {
        PageFactory.initElements(driver, this);
    }

    // ********** Elements **********

    @FindBy(xpath = "//h1[contains(text(),'Shopping Cart')]")
    WebElement shoppingCartTitle;

    @FindBy(xpath = "//table//a[contains(@href,'product')]")
    WebElement productName;

    @FindBy(xpath = "//input[contains(@name,'quantity')]")
    WebElement quantityBox;

    @FindBy(xpath = "//button[@data-original-title='Update']")
    WebElement updateButton;

    @FindBy(xpath = "//a[contains(text(),'Checkout')]")
    WebElement checkoutButton;

    @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
    WebElement successMessage;

    @FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
    WebElement warningMessage;


    // ********** Simple Methods **********

    public String getCartTitle() {
        return getTextFromElement(shoppingCartTitle);
    }

    public String getProductName() {
        return getTextFromElement(productName);
    }

    public void changeQuantity(String qty) {
        clearTextFromField(quantityBox);
                sendTextToElement(quantityBox, qty);
    }

    public void clickUpdateButton() {
        clickOnElement(updateButton);
    }

    public void clickCheckout() {
        clickOnElement(checkoutButton);
    }

    public String getSuccessMessage() {
        return getTextFromElement(successMessage);
    }

    public String getWarningMessage() {
        return getTextFromElement(warningMessage);
    }
}
