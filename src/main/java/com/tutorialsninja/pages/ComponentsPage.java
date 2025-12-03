package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComponentsPage extends Utility {

    // Constructor
    public ComponentsPage() {
        PageFactory.initElements(driver, this);
    }

    // ********** Elements **********

    // Page title: "Components"
    @FindBy(xpath = "//h2[contains(text(),'Components')]")
    WebElement componentsTitle;

    // Link: Show All Components
    @FindBy(xpath = "//a[contains(text(),'Show All Components')]")
    WebElement showAllComponentsLink;

    // Link: Monitors category
    @FindBy(linkText = "Monitors")
    WebElement monitorsLink;


    // ********** Simple Methods **********

    // Get the page title text
    public String getComponentsTitle() {
        return getTextFromElement(componentsTitle);
    }

    // Click "Show All Components"
    public void clickShowAll() {
        clickOnElement(showAllComponentsLink);
    }

    // Click "Monitors"
    public void clickMonitors() {
        clickOnElement(monitorsLink);
    }
}