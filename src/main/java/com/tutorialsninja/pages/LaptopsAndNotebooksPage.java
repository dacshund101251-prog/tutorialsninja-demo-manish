package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;




public class LaptopsAndNotebooksPage extends Utility {

    // Constructor
    public LaptopsAndNotebooksPage() {
        PageFactory.initElements(driver, this);
    }

    // ********** Elements **********

    // Page header text: "Laptops & Notebooks"
    @FindBy(xpath = "//h2[contains(text(),'Laptops & Notebooks')]")
    WebElement laptopsHeader;

    // Link to show all laptops and notebooks
    @FindBy(xpath = "//a[contains(text(),'Show All Laptops & Notebooks')]")
    WebElement showAllLaptopsLink;

    // Sort dropdown
    @FindBy(id = "input-sort")
    WebElement sortDropdown;

    // Example product: MacBook
    @FindBy(linkText = "MacBook")
    WebElement macBookItem;


    // ********** Simple Methods **********

    // Get header text
    public String getLaptopsHeader() {
        return getTextFromElement(laptopsHeader);
    }

    // Click "Show All Laptops & Notebooks"
    public void clickShowAllLaptops() {
        clickOnElement(showAllLaptopsLink);
    }

    // Select a sort option
    public void chooseSort(String sortOption) {
        selectByVisibleTextFromDropDown(sortDropdown, sortOption);
    }

    // Click on MacBook product
    public void clickMacBook() {
        clickOnElement(macBookItem);
    }

}
