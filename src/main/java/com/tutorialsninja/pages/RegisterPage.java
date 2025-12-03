package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends Utility {

    public RegisterPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[contains(text(),'Register Account')]")
    WebElement registerAccountHeading;

    @FindBy(id = "input-firstname")
    WebElement firstNameField;

    @FindBy(id = "input-lastname")
    WebElement lastNameField;

    @FindBy(id = "input-email")
    WebElement emailField;

    @FindBy(id = "input-telephone")
    WebElement telephoneField;

    @FindBy(id = "input-password")
    WebElement passwordField;

    @FindBy(id = "input-confirm")
    WebElement confirmPasswordField;

    @FindBy(xpath = "//input[@name='newsletter'][@value='1']")
    WebElement subscribeYesRadio;

    @FindBy(name = "agree")
    WebElement privacyPolicyCheckbox;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueButton;

    @FindBy(xpath = "//h1[contains(text(),'Your Account Has Been Created!')]")
    WebElement accountCreatedMessage;

    @FindBy(xpath = "//a[contains(text(),'Continue')]")
    WebElement finalContinueButton;


    // ---------------- METHODS --------------------

    public String getRegisterAccountText() {
        return getTextFromElement(registerAccountHeading);
    }

    public void enterFirstName(String text) {
        sendTextToElement(firstNameField, text);
    }

    public void enterLastName(String text) {
        sendTextToElement(lastNameField, text);
    }

    public void enterEmail(String text) {
        sendTextToElement(emailField, text);
    }

    public void enterTelephone(String text) {
        sendTextToElement(telephoneField, text);
    }

    public void enterPassword(String text) {
        sendTextToElement(passwordField, text);
    }

    public void enterConfirmPassword(String text) {
        sendTextToElement(confirmPasswordField, text);
    }

    public void selectSubscribeYes() {
        clickOnElement(subscribeYesRadio);
    }

    public void clickOnPrivacyPolicy() {
        clickOnElement(privacyPolicyCheckbox);
    }

    public void clickContinueButton() {
        clickOnElement(continueButton);
    }

    public String getAccountCreatedMessage() {
        return getTextFromElement(accountCreatedMessage);
    }

    public void clickFinalContinueButton() {
        clickOnElement(finalContinueButton);
    }
}