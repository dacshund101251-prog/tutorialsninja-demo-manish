package com.tutorialsninja.testsuite;

import com.tutorialsninja.utilities.Utility;
import junit.framework.Assert;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TopMenuTest extends Utility {

    // -------------------------------
    // LOCATORS
    // -------------------------------
    By desktopsMenu = By.xpath("//a[text()='Desktops']");
    By laptopsMenu = By.xpath("//a[text()='Laptops & Notebooks']");
    By componentsMenu = By.xpath("//a[text()='Components']");

    By topMenuOptions = By.xpath("//nav//a");  // for reusable method

    By pageHeading = By.xpath("//h2");  // page heading

    // ------------------------------------------------
    // REUSABLE METHOD: Click Menu By Passing Text
    // ------------------------------------------------
    public void selectMenu(String menuText) {
        // From the list of all top menu items, find the one matching parameter and click it
        for (var element : webElementList(topMenuOptions)) {
            if (element.getText().equalsIgnoreCase(menuText)) {
                clickOnElement(element);
                break;
            }
        }
    }

    // ---------------------------------------------------------
    // TEST CASE 1: Navigate to Desktops
    // ---------------------------------------------------------
    @Test(groups = {"sanity", "regression"})
    public void verifyUserShouldNavigateToDesktopsPageSuccessfully() {

        // Step 1: Hover Desktops and click
        mouseHoverToElement(desktopsMenu);
        clickOnElement(desktopsMenu);

        // Step 2: Call reusable method
        selectMenu("Show All Desktops");

        // Step 3: Verify heading
        Assert.assertEquals(getTextFromElement(pageHeading), "Desktops",
                "ERROR → User NOT on Desktops page!");
    }

    // ---------------------------------------------------------
    // TEST CASE 2: Navigate to Laptops & Notebooks
    // ---------------------------------------------------------
    @Test(groups = {"smoke", "regression"})
    public void verifyUserShouldNavigateToLaptopsAndNotebooksPageSuccessfully() {

        // Step 1: Hover Laptops & Notebooks and click
        mouseHoverToElement(laptopsMenu);
        clickOnElement(laptopsMenu);

        // Step 2: Call reusable method
        selectMenu("Show All Laptops & Notebooks");

        // Step 3: Verify heading
        Assert.assertEquals(getTextFromElement(pageHeading), "Laptops & Notebooks",
                "ERROR → User NOT on Laptops & Notebooks page!");
    }

    // ---------------------------------------------------------
    // TEST CASE 3: Navigate to Components
    // ---------------------------------------------------------
    @Test(groups =  "regression")
    public void verifyUserShouldNavigateToComponentsPageSuccessfully() {

        // Step 1: Hover Components and click
        mouseHoverToElement(componentsMenu);
        clickOnElement(componentsMenu);

        // Step 2: Call reusable method
        selectMenu("Show All Components");

        // Step 3: Verify heading
        Assert.assertEquals(getTextFromElement(pageHeading), "Components",
                "ERROR → User NOT on Components page!");
    }
}