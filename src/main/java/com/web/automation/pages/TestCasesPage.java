package com.web.automation.pages;

import com.web.automation.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

/**
 * Author: Priyanka
 * Description: This class represents the Test Cases Page of the Automation Exercise website.
 *              It contains locators and actions to navigate to the Test Cases page
 *              and validate the page title.
 */
public class TestCasesPage extends Utility {

    // -------------------- Locators -------------------- //

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Test Cases']")
    WebElement TestCaseLink; // Link to navigate to Test Cases page

    @CacheLookup
    @FindBy(xpath = "//b[normalize-space()='Test Cases']")
    WebElement TestCaseTitle; // Title text of the Test Cases page


    // -------------------- Actions / Methods -------------------- //

    /**
     * Click on Test Cases link in navigation
     */
    public void clickOnTestcaseLink() {
        clickOnElement(TestCaseLink);
    }

    /**
     * Validate the title of Test Cases page
     * @param expected Expected title text
     */
    public void validateTestcaseTitle(String expected) {
        verifyText(getTextFromElement(TestCaseTitle), expected, "Message not displayed as expected");
    }
}
