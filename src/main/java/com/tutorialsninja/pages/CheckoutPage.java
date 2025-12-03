package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends Utility {

    // Constructor
    public CheckoutPage() {
        PageFactory.initElements(driver, this);
    }

    // ********** Elements **********

    // Page title
    @FindBy(xpath = "//h1[contains(text(),'Checkout')]")
    WebElement checkoutTitle;

    // New/Returning customer continue button
    @FindBy(id = "button-account")
    WebElement continueCheckoutButton;

    // Guest checkout radio button
    @FindBy(xpath = "//input[@value='guest']")
    WebElement guestCheckoutOption;

    // Continue button after selecting guest
    @FindBy(id = "button-guest")
    WebElement continueGuestButton;

    // Billing Details Fields
    @FindBy(id = "input-payment-firstname")
    WebElement firstNameBox;

    @FindBy(id = "input-payment-lastname")
    WebElement lastNameBox;

    @FindBy(id = "input-payment-email")
    WebElement emailBox;

    @FindBy(id = "input-payment-telephone")
    WebElement phoneBox;

    @FindBy(id = "input-payment-address-1")
    WebElement addressBox;

    @FindBy(id = "input-payment-city")
    WebElement cityBox;

    @FindBy(id = "input-payment-postcode")
    WebElement postcodeBox;

    @FindBy(id = "input-payment-country")
    WebElement countryDropdown;

    @FindBy(id = "input-payment-zone")
    WebElement regionDropdown;

    // Continue after filling billing form
    @FindBy(id = "button-payment-address")
    WebElement continueBillingButton;

    // Add comment text area
    @FindBy(name = "comment")
    WebElement commentBox;

    // Agree to terms checkbox
    @FindBy(name = "agree")
    WebElement termsCheckbox;

    // Continue to payment
    @FindBy(id = "button-payment-method")
    WebElement continuePaymentButton;

    // Warning message
    @FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
    WebElement warningMessage;


    // ********** Simple Methods **********

    public String getCheckoutTitle() {
        return getTextFromElement(checkoutTitle);
    }

    public void clickContinueCheckout() {
        clickOnElement(continueCheckoutButton);
    }

    public void selectGuestCheckout() {
        clickOnElement(guestCheckoutOption);
    }

    public void clickContinueGuest() {
        clickOnElement(continueGuestButton);
    }

    public void enterFirstName(String firstName) {
        sendTextToElement(firstNameBox, firstName);
    }

    public void enterLastName(String lastName) {
        sendTextToElement(lastNameBox, lastName);
    }

    public void enterEmail(String email) {
        sendTextToElement(emailBox, email);
    }

    public void enterPhone(String phone) {
        sendTextToElement(phoneBox, phone);
    }

    public void enterAddress(String address) {
        sendTextToElement(addressBox, address);
    }

    public void enterCity(String city) {
        sendTextToElement(cityBox, city);
    }

    public void enterPostcode(String postcode) {
        sendTextToElement(postcodeBox, postcode);
    }

    public void selectCountry(String country) {
        selectByVisibleTextFromDropDown(countryDropdown, country);
    }

    public void selectRegion(String region) {
        selectByVisibleTextFromDropDown(regionDropdown, region);
    }

    public void clickContinueBilling() {
        clickOnElement(continueBillingButton);
    }

    public void enterComment(String comment) {
        sendTextToElement(commentBox, comment);
    }

    public void acceptTerms() {
        clickOnElement(termsCheckbox);
    }

    public void clickContinuePayment() {
        clickOnElement(continuePaymentButton);
    }

    public String getWarningText() {
        return getTextFromElement(warningMessage);
    }
}