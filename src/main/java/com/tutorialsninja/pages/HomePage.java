package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


    public class HomePage extends Utility {

        public HomePage() {
            PageFactory.initElements(driver, this);
        }

        @FindBy(linkText = "Desktops")
        WebElement desktopsTab;

        @FindBy(linkText = "Laptops & Notebooks")
        WebElement laptopsAndNotebooksTab;

        @FindBy(linkText = "Components")
        WebElement componentsTab;

        @FindBy(xpath = "//a[text()='Show All Desktops']")
        WebElement showAllDesktops;

        @FindBy(xpath = "//a[text()='Show All Laptops & Notebooks']")
        WebElement showAllLaptops;

        @FindBy(xpath = "//a[text()='Show All Components']")
        WebElement showAllComponents;

        public void hoverAndClickDesktops() {
            mouseHoverToElementAndClick(desktopsTab);
        }

        public void hoverAndClickLaptops() {
            mouseHoverToElementAndClick(laptopsAndNotebooksTab);
        }

        public void hoverAndClickComponents() {
            mouseHoverToElementAndClick(componentsTab);
        }

        public void selectMenu(String menu) {
            if (menu.equalsIgnoreCase("Show All Desktops")) {
                clickOnElement(showAllDesktops);
            } else if (menu.equalsIgnoreCase("Show All Laptops & Notebooks")) {
                clickOnElement(showAllLaptops);
            } else if (menu.equalsIgnoreCase("Show All Components")) {
                clickOnElement(showAllComponents);
            }
        }
    }

