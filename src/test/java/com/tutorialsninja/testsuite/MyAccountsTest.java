package com.tutorialsninja.testsuite;

import com.tutorialsninja.pages.LoginPage;
import com.tutorialsninja.pages.MyAccountPage;
import com.tutorialsninja.pages.RegisterPage;
import com.tutorialsninja.testbase.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MyAccountsTest extends BaseTest {

    MyAccountPage myAccountPage = new MyAccountPage();
    RegisterPage registerPage = new RegisterPage();
    LoginPage loginPage = new LoginPage();

    // ***************************************
    // Test Case 1
    // ***************************************
    @Test(groups = {"sanity", "regression"})
    public void verifyUserShouldNavigateToRegisterPageSuccessfully() {

        myAccountPage.clickOnMyAccountLink();
        myAccountPage.selectMyAccountOptions("Register");

        String expected = "Register Account";
        String actual = registerPage.getRegisterAccountText();

        Assert.assertEquals(actual, expected, "Register page not displayed");
    }

    // ***************************************
    // Test Case 2
    // ***************************************
    @Test(groups = {"smoke", "regression"})
    public void verifyUserShouldNavigateToLoginPageSuccessfully() {

        myAccountPage.clickOnMyAccountLink();
        myAccountPage.selectMyAccountOptions("Login");

        String expected = "Returning Customer";
        String actual = loginPage.getReturningCustomerText();

        Assert.assertEquals(actual, expected, "Login page not displayed");
    }

    // ***************************************
    // Test Case 3
    // ***************************************
    @Test(groups =  "regression")
    public void verifyThatUserRegisterAccountSuccessfully() {

        myAccountPage.clickOnMyAccountLink();
        myAccountPage.selectMyAccountOptions("Register");

        // === Fill registration form ===
        registerPage.enterFirstName("MANISH");
        registerPage.enterLastName("CHAUHAN");
        registerPage.enterEmail("dhruvsoni2808@gmail.com");
        registerPage.enterTelephone("123456789");
        registerPage.enterPassword("280828");
        registerPage.enterConfirmPassword("280828");

        registerPage.selectSubscribeYes();
        registerPage.clickOnPrivacyPolicy();
        registerPage.clickContinueButton();

        // === Verify account created ===
        String expectedMessage = "Your Account Has Been Created!";
        String actualMessage = registerPage.getAccountCreatedMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Account not created");

        registerPage.clickFinalContinueButton();

        // === Logout ===
        myAccountPage.clickOnMyAccountLink();
        myAccountPage.selectMyAccountOptions("Logout");

        String expectedLogout = "Account Logout";
        String actualLogout = myAccountPage.getLogoutText();

        Assert.assertEquals(actualLogout, expectedLogout);

        myAccountPage.clickContinueAfterLogout();
    }

    // ***************************************
    // Test Case 4
    // ***************************************
    @Test(groups =  "regression")
    public void verifyThatUserShouldLoginAndLogoutSuccessfully() {

        myAccountPage.clickOnMyAccountLink();
        myAccountPage.selectMyAccountOptions("Login");

        loginPage.enterEmail("mann_642@yahoo.com");
        loginPage.enterPassword("mann101251");
        loginPage.clickLoginButton();

        // Verify My Account text
        Assert.assertEquals(myAccountPage.getMyAccountTitleText(), "My Account", "Login failed");

        // Logout
        myAccountPage.clickOnMyAccountLink();
        myAccountPage.selectMyAccountOptions("Logout");

        Assert.assertEquals(myAccountPage.getLogoutText(), "Account Logout");

        myAccountPage.clickContinueAfterLogout();
    }
}