package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage extends Utility {

    public ProductPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1")
    WebElement productTitle;

    @FindBy(id = "input-quantity")
    WebElement qtyField;

    @FindBy(id = "button-cart")
    WebElement addToCartBtn;

    @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
    WebElement successMsg;

    public String getProductName() {
        return getTextFromElement(productTitle);
    }

    public void enterQuantity(String qty) {
        qtyField.clear();
        qtyField.sendKeys(qty);
    }

    public void addToCart() {
        clickOnElement(addToCartBtn);
    }

    public String getSuccessMessage() {
        return getTextFromElement(successMsg);
    }
}

