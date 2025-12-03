package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class DesktopsPage extends Utility {

    // -------------------- LOCATORS -------------------- //

    @CacheLookup
    @FindBy(xpath = "//span[text()='Currency']")
    WebElement currencyDropdown;

    @CacheLookup
    @FindBy(css = "button[name='GBP']")
    WebElement poundSterling;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Desktops']")
    WebElement desktopsTab;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Show AllDesktops']")
    WebElement showAllDesktops;

    @CacheLookup
    @FindBy(xpath = "//h4")
    List<WebElement> productNames;

    @CacheLookup
    @FindBy(id = "input-sort")
    WebElement sortDropdown;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='HP LP3065']")
    WebElement hpLP3065;

    @CacheLookup
    @FindBy(xpath = "//h1[normalize-space()='HP LP3065']")
    WebElement productHeader;

    @CacheLookup
    @FindBy(id = "input-option225")
    WebElement deliveryDateField;

    @CacheLookup
    @FindBy(id = "input-quantity")
    WebElement quantityField;

    @CacheLookup
    @FindBy(id = "button-cart")
    WebElement addToCartButton;

    @CacheLookup
    @FindBy(css = ".alert.alert-success.alert-dismissible")
    WebElement successMessage;

    @CacheLookup
    @FindBy(xpath = "//a[contains(text(),'shopping cart')]")
    WebElement shoppingCartLink;

    @CacheLookup
    @FindBy(xpath = "//h1[contains(text(),'Shopping Cart')]")
    WebElement shoppingCartTitle;

    @CacheLookup
    @FindBy(xpath = "//table[@class='table table-bordered']//a[text()='HP LP3065']")
    WebElement shoppingCartProductName;

    @CacheLookup
    @FindBy(xpath = "//small[contains(text(),'Delivery Date')]")
    WebElement shoppingCartDeliveryDate;

    @CacheLookup
    @FindBy(xpath = "//td[normalize-space()='Product21']")
    WebElement shoppingCartModel;

    @CacheLookup
    @FindBy(xpath = "//td[contains(text(),'£74.73')]")
    WebElement shoppingCartTotal;

    @CacheLookup
    @FindBy(xpath = "//i[@class='fa fa-calendar']")
    WebElement calendar;

    @CacheLookup
    @FindBy(css = "div.datepicker-days th.picker-switch")
    WebElement monthYearHeader;

    @CacheLookup
    @FindBy(css = "div.datepicker-days th.next")
    WebElement nextButton;

    @FindBy(xpath = "//table[@class='table-condensed']//td")
    List<WebElement> allDates;

    @FindBy(xpath = "//h2[normalize-space()='Desktops']")
    WebElement desktopText;


    // -------------------- ACTION METHODS -------------------- //


    //Hover on currency dropdown
    public void hoverOnCurrency() {
        clickOnElement(currencyDropdown);
    }


    //Select Pound Sterling
    public void selectPoundSterling() {
        clickOnElement(poundSterling);
    }


    //Hover on Desktops tab
    public void hoverOnDesktopsTab() {
        mouseHoverToElement(desktopsTab);
    }

    //Click Show All Desktops
    public void clickShowAllDesktops() {
        clickOnElement(showAllDesktops);
    }

    //Sort products by Name (A - Z)
    public void sortProductsAToZ() {
        selectByVisibleTextFromDropDown(sortDropdown, "Name (A - Z)");
    }

    //Select HP LP3065 product
    public void clickOnHPLP3065() {
        clickOnElement(hpLP3065);
    }

    //Verify product text
    public String getDesktopText() {
        return getTextFromElement(desktopText);
    }


    //Verify product text
    public String getHPLP3065Text() {
        return getTextFromElement(productHeader);
    }


    //Enter quantity
    public void enterQuantity(String qty) {
        quantityField.clear();
        sendTextToElement(quantityField, qty);
    }


    //Add to cart
    public void clickAddToCart() {
        clickOnElement(addToCartButton);
    }


    //Get success message
    public String getSuccessMessage() {
        return getTextFromElement(successMessage);
    }


    //Click “shopping cart” link inside success message
    public void clickShoppingCartLink() {
        clickOnElement(shoppingCartLink);
    }


    //Verify Shopping Cart title text
    public String getShoppingCartTitle() {
        return getTextFromElement(shoppingCartTitle);
    }

    //Verify product name in cart
    public String getProductNameInCart() {
        return getTextFromElement(shoppingCartProductName);
    }

    //Verify delivery date from cart
    public String getDeliveryDateInCart() {
        return getTextFromElement(shoppingCartDeliveryDate);
    }

    //Verify model
    public String getProductModelInCart() {
        return getTextFromElement(shoppingCartModel);
    }

    //Verify total
    public String getTotalAmountInCart() {
        return getTextFromElement(shoppingCartTotal);
    }

    public void selectDeliveryDate(String year, String month, String day) {

        // Open the calendar
        clickOnElement(calendar);

        String expectedMonthYear = month + " " + year;
        System.out.println(expectedMonthYear);
        System.out.println( getTextFromElement(monthYearHeader));
        // Loop until the correct month & year appear
        while (true) {

            String displayedMonthYear = getTextFromElement(monthYearHeader);

            if (displayedMonthYear.equals(expectedMonthYear)) {
                break;
            } else {
                clickOnElement(nextButton);  // Click > to go forward
            }
        }

        // Select the correct day
        for (WebElement d : allDates) {
            if (d.getText().equals(day)) {
                d.click();
                break;
            }
        }
    }

    /**
     * Hover on Desktops, click Show All Desktops, sort products by Z to A,
     */
    public void verifyProductsSortedZToA() {

        //  Get current product names
        List<String> expectedList = new ArrayList<>();
        for (WebElement e : productNames) {
            expectedList.add(e.getText());
        }
        System.out.println(expectedList);

        // Sort in descending alphabetical order
        expectedList.sort(String.CASE_INSENSITIVE_ORDER.reversed());
        System.out.println(expectedList);

        // Select "Name: Z to A" from dropdown
        selectByIndexFromDropDown(sortDropdown, 2);

        //  Fetch all product names AFTER sorting
        List<WebElement> productElements = driver.findElements(By.xpath("//h4"));
        //  Get product names after sorting

        List<String> actualList = new ArrayList<>();
        for (WebElement e : productElements) {
            actualList.add(e.getText());
        }

        System.out.println(actualList);
    }
}