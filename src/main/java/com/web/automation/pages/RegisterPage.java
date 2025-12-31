package com.web.automation.pages;

import com.web.automation.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

/**
 * Author: Priyanka
 * Description: This class represents the Register Page of the Automation Exercise website.
 *              It contains WebElements and actions for user registration, account creation,
 *              and deletion.
 */
public class RegisterPage extends Utility {

    // -------------------- Locators -------------------- //

    @CacheLookup
    @FindBy(xpath = "//img[@alt='Website for automation practice']")
    WebElement HomePageTitle; // Home page title image

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Signup / Login']")
    WebElement signUpLoginButton; // Signup/Login button

    @CacheLookup
    @FindBy(xpath = "//h2[normalize-space()='New User Signup!']")
    WebElement newUserSignupMessage; // New User Signup message

    @FindBy(xpath = "//button[contains(@class,'fc-cta-consent') and .//p[text()='Consent']]")
    WebElement consentButton; // Consent popup button

    @FindBy(xpath = "//input[@placeholder='Name']")
    WebElement enterName; // Name input field

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement enterEmail; // Email input field

    @FindBy(xpath = "//button[normalize-space()='Signup']")
    WebElement clickOnSignUpButton; // Signup button

    @FindBy(xpath = "//b[normalize-space()='Enter Account Information']")
    WebElement accountMessage; // Account info message after signup

    @FindBy(xpath = "//input[@id='id_gender2']")
    WebElement radioFemaleButton; // Female title radio button

    @FindBy(xpath = "//input[@id='id_gender1']")
    WebElement radioMaleButton; // Male title radio button

    @FindBy(xpath = "//input[@id='password']")
    WebElement enterPassword; // Password input

    @FindBy(xpath = "//select[@id='days']")
    WebElement selectDates; // Dropdown for day

    @FindBy(xpath = "//select[@id='months']")
    WebElement selectMonths; // Dropdown for month

    @FindBy(xpath = "//select[@id='years']")
    WebElement selectYears; // Dropdown for year

    @FindBy(xpath = "//input[@id='newsletter']")
    WebElement checkOnNewsLetter; // Newsletter checkbox

    @FindBy(xpath = "//input[@id='optin']")
    WebElement checkOnOffer; // Special offers checkbox

    @FindBy(xpath = "//input[@id='first_name']")
    WebElement enterFirstName; // First name field

    @FindBy(xpath = "//input[@id='last_name']")
    WebElement lastNameField; // Last name field

    @FindBy(xpath = "//input[@id='company']")
    WebElement companyField; // Company field

    @FindBy(xpath = "//input[@id='address1']")
    WebElement address1Field; // Address line 1

    @FindBy(xpath = "//input[@id='address2']")
    WebElement address2Field; // Address line 2

    @FindBy(xpath = "//select[@id='country']")
    WebElement countryDropdown; // Country dropdown

    @FindBy(xpath = "//input[@id='state']")
    WebElement stateField; // State field

    @FindBy(xpath = "//input[@id='city']")
    WebElement cityField; // City field

    @FindBy(xpath = "//input[@id='zipcode']")
    WebElement zipcodeField; // Zipcode field

    @FindBy(xpath = "//input[@id='mobile_number']")
    WebElement mobileNumberField; // Mobile number field

    @FindBy(xpath = "//button[normalize-space()='Create Account']")
    WebElement createAccountButton; // Create Account button

    @FindBy(xpath = "//b[normalize-space()='Account Created!']")
    WebElement accountCreated; // Account Created message

    @FindBy(xpath = "//a[normalize-space()='Continue']")
    WebElement continueAccountCreated; // Continue button after account creation

    @FindBy(xpath = "//a[contains(text(),'Logged in as')]/b")
    WebElement loggedInUserName; // Logged-in username display

    @FindBy(xpath = "//a[normalize-space()='Delete Account']")
    WebElement deleteAccount; // Delete Account button

    @FindBy(xpath = "//b[normalize-space()='Account Deleted!']")
    WebElement accountDeleteMessage; // Account Deleted message


    // -------------------- Methods / Actions -------------------- //

    /**
     * Validates that homepage title is visible
     */
    public void validateHomepageTitle() {
        String actual = HomePageTitle.getAttribute("alt");
        Assert.assertEquals(actual, "Website for automation practice");
    }

    /**
     * Click on Signup/Login button
     */
    public void clickOnLoginButton() {
        clickOnElement(signUpLoginButton);
    }

    /**
     * Verify New User Signup message
     */
    public void verifyNewUserMessage(String expected) {
        verifyText(getTextFromElement(newUserSignupMessage), expected, "Message not displayed as expected");
    }

    /**
     * Click consent popup if present
     */
    public void clickConsentIfPresent() {
        try {
            if (consentButton.isDisplayed()) {
                consentButton.click();
            }
        } catch (Exception ignored) {
            // Consent popup not visible, ignore
        }
    }

    /**
     * Enter name in signup form
     */
    public void enterNewName(String name) {
        sendTextToElement(enterName, name);
    }

    /**
     * Enter email in signup form
     */
    public void enterNewEmail(String email) {
        sendTextToElement(enterEmail, email);
    }

    /**
     * Click Signup button
     */
    public void clickOnSignUpButton() {
        clickOnElement(clickOnSignUpButton);
    }

    /**
     * Verify 'Enter Account Information' message
     */
    public void verifyAccountMessage(String expected) {
        verifyText(getTextFromElement(accountMessage), expected, "Result is not as expected");
    }

    /**
     * Select title (Mr/Ms)
     */
    public void selectTitle(String title) {
        if (title.equals("Mr")) {
            clickOnElement(radioMaleButton);
        } else {
            clickOnElement(radioFemaleButton);
        }
    }

    /**
     * Enter password
     */
    public void enterPassword(String password) {
        sendTextToElement(enterPassword, password);
    }

    /**
     * Select date, month, and year
     */
    public void selectDate(String day) {
        selectByValueFromDropDown(selectDates, day);
    }

    public void selectMonth(String month) {
        selectByVisibleTextFromDropDown(selectMonths, month);
    }

    public void selectYear(String year) {
        selectByValueFromDropDown(selectYears, year);
    }

    /**
     * Enable/disable newsletter and offers
     */
    public void enableNewsletter(boolean enable) {
        if (enable && !checkOnNewsLetter.isSelected()) clickOnElement(checkOnNewsLetter);
        else if (!enable && checkOnNewsLetter.isSelected()) clickOnElement(checkOnNewsLetter);
    }

    public void enableOffers(boolean enable) {
        if (enable && !checkOnOffer.isSelected()) clickOnElement(checkOnOffer);
        else if (!enable && checkOnOffer.isSelected()) clickOnElement(checkOnOffer);
    }

    // -------------------- Account Details -------------------- //

    public void enterFirstName(String firstName) {
        sendTextToElement(enterFirstName, firstName);
    }

    public void enterLastName(String lastName) {
        sendTextToElement(lastNameField, lastName);
    }

    public void enterCompany(String company) {
        sendTextToElement(companyField, company);
    }

    public void enterAddress1(String address1) {
        sendTextToElement(address1Field, address1);
    }

    public void enterAddress2(String address2) {
        sendTextToElement(address2Field, address2);
    }

    public void selectCountry(String country) {
        selectByValueFromDropDown(countryDropdown, country);
    }

    public void enterState(String state) {
        sendTextToElement(stateField, state);
    }

    public void enterCity(String city) {
        sendTextToElement(cityField, city);
    }

    public void enterZipcode(String zipcode) {
        sendTextToElement(zipcodeField, zipcode);
    }

    public void enterMobileNumber(String mobileNumber) {
        sendTextToElement(mobileNumberField, mobileNumber);
    }

    public void clickCreateAccount() {
        clickOnElement(createAccountButton);
    }

    public void validateMessageNewAccountCreated(String expected) {
        verifyText(getTextFromElement(accountCreated), expected, "Result is not as expected");
    }

    public void clickOnContinueAccountCreated() {
        clickOnElement(continueAccountCreated);
    }

    public void verifyLoggedInUserName(String expectedName) {
        String actualName = loggedInUserName.getText().trim();
        verifyText(actualName, expectedName, "Logged in username does not match");
    }

    public void clickOnDeleteAccount() {
        clickOnElement(deleteAccount);
    }

    public void validateMessageAfterDelete(String expected) {
        verifyText(getTextFromElement(accountDeleteMessage), expected, "Account Deleted Message not displayed");
    }
}
