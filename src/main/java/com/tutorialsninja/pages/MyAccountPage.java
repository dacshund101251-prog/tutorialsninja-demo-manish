package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class MyAccountPage extends Utility {

    public MyAccountPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[contains(text(),'My Account')]")
    WebElement myAccountLink;

    @FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//li")
    List<WebElement> myAccountOptions;

    @FindBy(xpath = "//h1[contains(text(),'Account Logout')]")
    WebElement accountLogoutText;

    @FindBy(xpath = "//a[contains(text(),'Continue')]")
    WebElement continueAfterLogoutButton;

    @FindBy(xpath = "//h2[contains(text(),'My Account')]")
    WebElement myAccountTitle;


    // ----------------- METHODS -----------------

    public void clickOnMyAccountLink() {
        clickOnElement(myAccountLink);
    }

    public void selectMyAccountOptions(String option) {
        for (WebElement e : myAccountOptions) {
            if (e.getText().equalsIgnoreCase(option)) {
                clickOnElement(e);
                break;
            }
        }
    }

    public String getLogoutText() {
        return getTextFromElement(accountLogoutText);
    }

    public void clickContinueAfterLogout() {
        clickOnElement(continueAfterLogoutButton);
    }

    public String getMyAccountTitleText() {
        return getTextFromElement(myAccountTitle);
    }
}