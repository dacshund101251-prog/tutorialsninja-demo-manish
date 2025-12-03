package com.tutorialsninja.testsuite;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


public class LaptopsAndNotebooksTest extends Utility {

    // LOCATORS
    By laptopsAndNotebooksMenu = By.xpath("//a[text()='Laptops & Notebooks']");
    By showAllLaptops = By.xpath("//a[text()='Show All Laptops & Notebooks']");
    By sortByDropdown = By.id("input-sort");
    By macbookLink = By.xpath("//a[text()='MacBook']");
    By macbookText = By.xpath("//h1[text()='MacBook']");
    By addToCartBtn = By.id("button-cart");
    By successMessage = By.cssSelector(".alert-success");
    By shoppingCartLink = By.xpath("//a[contains(text(),'shopping cart')]");
    By shoppingCartHeading = By.xpath("//h1[contains(text(),'Shopping Cart')]");
    By productNameInCart = By.xpath("//table//td/a[text()='MacBook']");
    By qtyField = By.xpath("//input[contains(@name,'quantity')]");
    By updateButton = By.xpath("//button[@data-original-title='Update']");
    By updateSuccessMessage = By.cssSelector(".alert-success");
    By totalAmount = By.xpath("//tbody/tr/td[6]");
    By checkoutButton = By.xpath("//a[text()='Checkout']");
    By checkoutHeading = By.xpath("//h1[text()='Checkout']");
    By newCustomerText = By.xpath("//h2[text()='New Customer']");
    By guestCheckoutRadio = By.xpath("//input[@value='guest']");
    By guestContinueBtn = By.id("button-account");

    // Billing form locators
    By firstName = By.id("input-payment-firstname");
    By lastName = By.id("input-payment-lastname");
    By email = By.id("input-payment-email");
    By phone = By.id("input-payment-telephone");
    By address1 = By.id("input-payment-address-1");
    By city = By.id("input-payment-city");
    By postcode = By.id("input-payment-postcode");
    By countryDropdown = By.id("input-payment-country");
    By stateDropdown = By.id("input-payment-zone");
    By billingContinueBtn = By.id("button-guest");

    // Delivery comment, terms & continue
    By commentBox = By.name("comment");
    By termsCheckbox = By.name("agree");
    By finalContinueBtn = By.id("button-payment-method");
    By warningMessage = By.cssSelector(".alert-danger");

    // -------------------------------------------------
    // TEST CASE 1: Verify price sorting high → low
    // -------------------------------------------------
    @Test(groups = {"sanity", "regression"})
    public void verifyProductsPriceDisplayHighToLowSuccessfully() {

        // Step 1: Mouse hover Laptops & Notebooks
        mouseHoverToElement(laptopsAndNotebooksMenu);

        // Step 2: Click "Show All"
        clickOnElement(showAllLaptops);

        // Step 3: Sort High > Low
        selectByVisibleTextFromDropDown(sortByDropdown, "Price (High > Low)");

        // Step 4: Verify sorting (Beginner method)
        // Get list of prices
        var prices = webElementList(By.cssSelector(".product-layout .price"));

        boolean isSorted = true;

        // Compare adjacent prices
        for (int i = 0; i < prices.size() - 1; i++) {
            double price1 = Double.parseDouble(prices.get(i).getText().replace("£", "").trim());
            double price2 = Double.parseDouble(prices.get(i + 1).getText().replace("£", "").trim());

            if (price1 < price2) {
                isSorted = false;
                break;
            }
        }

        Assert.assertTrue(isSorted, "Prices NOT sorted High → Low!");
    }

    // -------------------------------------------------
    // TEST CASE 2: Verify user places order successfully
    // -------------------------------------------------
    @Test(groups = {"smoke", "regression"})
    public void verifyThatUserPlaceOrderSuccessfully() {

        // Step 1–2: Hover → Show All
        mouseHoverToElement(laptopsAndNotebooksMenu);
        clickOnElement(showAllLaptops);

        // Step 3: Sort High → Low
        selectByVisibleTextFromDropDown(sortByDropdown, "Price (High > Low)");

        // Step 4: Select MacBook
        clickOnElement(macbookLink);

        // Step 5: Verify "MacBook"
        Assert.assertEquals(getTextFromElement(macbookText), "MacBook");

        // Step 6: Add to cart
        clickOnElement(addToCartBtn);

        // Step 7: Verify success message
        verifyIncludeText(getTextFromElement(successMessage),
                "Success: You have added MacBook");

        // Step 8: Click Shopping Cart link
        clickOnElement(shoppingCartLink);

        // Step 9: Verify heading
        verifyIncludeText(getTextFromElement(shoppingCartHeading), "Shopping Cart");

        // Step 10: Verify product name
        Assert.assertEquals(getTextFromElement(productNameInCart), "MacBook");

        // Step 11: Change quantity
        clearTextFromField(qtyField);
        sendTextToElement(qtyField, "2");

        // Step 12: Update cart
        clickOnElement(updateButton);

        // Step 13: Verify update message
        verifyIncludeText(getTextFromElement(updateSuccessMessage), "Success:");

        // Step 14: Verify total
        Assert.assertEquals(getTextFromElement(totalAmount), "£737.45");

        // Step 15: Click Checkout
        clickOnElement(checkoutButton);

        // Step 16: Verify Checkout heading
        verifyIncludeText(getTextFromElement(checkoutHeading), "Checkout");

        // Step 17: Verify New Customer
        Assert.assertEquals(getTextFromElement(newCustomerText), "New Customer");

        // Step 18: Guest checkout
        clickOnElement(guestCheckoutRadio);

        // Step 19: Continue
        clickOnElement(guestContinueBtn);

        // Step 20: Fill mandatory fields
        sendTextToElement(firstName, "John");
        sendTextToElement(lastName, "Doe");
        sendTextToElement(email, "john" + generateRandomNumber() + "@gmail.com");
        sendTextToElement(phone, "1234567890");
        sendTextToElement(address1, "221B Baker Street");
        sendTextToElement(city, "London");
        sendTextToElement(postcode, "NW16XE");

        selectByVisibleTextFromDropDown(countryDropdown, "United Kingdom");
        selectByVisibleTextFromDropDown(stateDropdown, "Greater London");

        // Step 21: Continue
        clickOnElement(billingContinueBtn);

        // Step 22: Add comments
        sendTextToElement(commentBox, "Please deliver between 9 AM - 6 PM");

        // Step 23: Terms
        clickOnElement(termsCheckbox);

        // Step 24: Continue
        clickOnElement(finalContinueBtn);

        // Step 25: Verify warning
        verifyIncludeText(getTextFromElement(warningMessage),
                "Warning: Payment method required!");
    }
}