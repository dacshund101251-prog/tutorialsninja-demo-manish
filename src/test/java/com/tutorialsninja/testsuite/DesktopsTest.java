package com.tutorialsninja.testsuite;

import com.tutorialsninja.pages.DesktopsPage;
import com.tutorialsninja.pages.HomePage;
import com.tutorialsninja.testbase.BaseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

    public class DesktopsTest extends BaseTest {
        HomePage homePage;
        DesktopsPage desktopsPage;

        @BeforeMethod(alwaysRun = true)
        public void inIt() {
            homePage = new HomePage();
            desktopsPage = new DesktopsPage();
        }


        @Test(groups = {"sanity", "regression"})
        public void verifyProductArrangeInAlphabeticalOrder() {

            desktopsPage.hoverOnDesktopsTab();
            desktopsPage.clickShowAllDesktops();
            desktopsPage.verifyProductsSortedZToA();
        }

        @Test(groups = {"smoke", "regression"})
        public void verifyProductAddedToShoppingCartSuccessfully() {
            desktopsPage.hoverOnCurrency();
            desktopsPage.selectPoundSterling();
            desktopsPage.hoverOnDesktopsTab();
            desktopsPage.clickShowAllDesktops();
            desktopsPage.sortProductsAToZ();
            desktopsPage.clickOnHPLP3065();
            desktopsPage.selectDeliveryDate("2024", "November", "27");
            desktopsPage.enterQuantity("1");
            desktopsPage.clickAddToCart();
            String actualMessage = desktopsPage.getSuccessMessage();
            String expectedMessage = "Success: You have added HP LP3065 to your shopping cart!";
            verifyIncludeText(actualMessage, expectedMessage);
            desktopsPage.clickShoppingCartLink();
            actualMessage = desktopsPage.getShoppingCartTitle();
            expectedMessage = "Shopping Cart";
            verifyIncludeText(actualMessage, expectedMessage);
        }

    }


