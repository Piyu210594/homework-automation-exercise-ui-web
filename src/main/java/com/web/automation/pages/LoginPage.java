package com.web.automation.pages;

import com.web.automation.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Author: Priyanka
 * Description: This class represents the Login Page of the Automation Exercise website.
 *              It contains WebElements and actions related to user login, logout, and registration validation.
 */
public class LoginPage extends Utility {

    //-------------------- Locators --------------------------//

    @FindBy(xpath = "//h2[normalize-space()='Login to your account']")
    WebElement loginToYourAccountText; // Header text of login section

    @FindBy(xpath = "//input[@data-qa='login-email']")
    WebElement enterLoginEmail; // Email input for login

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement enterPassword; // Password input for login

    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement loginButton; // Login button

    @FindBy(xpath = "//p[normalize-space()='Your email or password is incorrect!']")
    WebElement errorMessage; // Error message for invalid login

    @FindBy(xpath = "//a[normalize-space()='Logout']")
    WebElement clickOnLogout; // Logout link/button

    @FindBy(xpath = "//p[normalize-space()='Email Address already exist!']")
    WebElement errorMessageOfEmailExist; // Error message for duplicate registration email

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement enterEmail; // Input field to enter email for signup

    //-------------------- Methods / Actions -------------------------------//

    /**
     * Verify that the login page title/text is displayed as expected
     * @param expected Expected login page header text
     */
    public void verifyTitleOfLogin(String expected) {
        verifyText(getTextFromElement(loginToYourAccountText), expected,
                "Login page header text mismatch");
    }

    /**
     * Enter login credentials
     * @param email User email
     * @param password User password
     */
    public void enterEmailPassword(String email, String password) {
        sendTextToElement(enterLoginEmail, email);
        sendTextToElement(enterPassword, password);
    }

    /**
     * Click on Login button
     */
    public void clickOnLoginButton() {
        clickOnElement(loginButton);
    }

    /**
     * Validate error message displayed on invalid login
     * @param expected Expected error message
     */
    public void validateErrorMessage(String expected) {
        verifyText(getTextFromElement(errorMessage), expected,
                "Login error message mismatch");
    }

    /**
     * Click on Logout button
     */
    public void clickOnLogoutButton() {
        clickOnElement(clickOnLogout);
    }

    /**
     * Enter email in registration field
     * @param regEmail Email to register
     */
    public void enterRegisterEmail(String regEmail) {
        sendTextToElement(enterEmail, regEmail);
    }

    /**
     * Validate error message when email already exists
     * @param expected Expected error message
     */
    public void validateErrorEmailMessage(String expected) {
        verifyText(getTextFromElement(errorMessageOfEmailExist), expected,
                "Duplicate email error message mismatch");
    }
}
