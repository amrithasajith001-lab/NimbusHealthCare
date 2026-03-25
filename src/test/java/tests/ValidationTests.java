package tests;

import data.TestData;
import helpers.DriverFactory;
import helpers.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.QuizPage;

public class ValidationTests {
    private WebDriver driver;
    private QuizPage quizPage;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.initDriver("chrome");
        driver.get(TestData.BASE_URL);
        quizPage = new QuizPage(driver);
    }

    @Test
    public void testUnderageValidation() {
        quizPage.clickStartQuiz();
        quizPage.selectState("Texas");
        
        quizPage.enterDOB("05", "12", TestData.UNDERAGE_DOB_YYYY);
        quizPage.selectSex();
        
        WaitHelper waitHelper = new WaitHelper(driver);
        try {
            WebElement errorMsg = waitHelper.waitForVisible(By.cssSelector(".error-message, [data-testid='error-msg'], .validation-error"));
            Assert.assertTrue(errorMsg.isDisplayed(), "Validation message not displayed for underage DOB");
        } catch (Exception e) {
            Assert.fail("Expected a validation error but none appeared");
        }
    }

    @Test
    public void testNegativeWeightValidation() {
        quizPage.clickStartQuiz();
        quizPage.selectState("Texas");
        quizPage.enterDOB(TestData.VALID_DOB_MM, TestData.VALID_DOB_DD, TestData.VALID_DOB_YYYY);
        quizPage.selectSex();
        
        quizPage.enterMetrics(TestData.VALID_HEIGHT_FT, TestData.VALID_HEIGHT_IN, TestData.INVALID_WEIGHT);
        
        WaitHelper waitHelper = new WaitHelper(driver);
        try {
            WebElement errorMsg = waitHelper.waitForVisible(By.cssSelector(".error-message, [data-testid='error-msg'], .validation-error"));
            Assert.assertTrue(errorMsg.isDisplayed(), "Validation message not displayed for invalid weight");
        } catch (Exception e) {
            Assert.fail("Expected a validation error but none appeared");
        }
    }
    
    @Test
    public void testInvalidEmailValidation() {
        quizPage.clickStartQuiz();
        quizPage.selectState("Texas");
        quizPage.enterDOB(TestData.VALID_DOB_MM, TestData.VALID_DOB_DD, TestData.VALID_DOB_YYYY);
        quizPage.selectSex();
        quizPage.enterMetrics(TestData.VALID_HEIGHT_FT, TestData.VALID_HEIGHT_IN, TestData.VALID_WEIGHT);
        quizPage.selectGoal();
        quizPage.selectExperienceFirstTime();
        
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.createAccount(TestData.INVALID_EMAIL, "TestPwd123!");
        
        WaitHelper waitHelper = new WaitHelper(driver);
        try {
            WebElement errorMsg = waitHelper.waitForVisible(By.cssSelector(".error-message, [data-testid='error-msg'], .validation-error, input:invalid"));
            Assert.assertTrue(errorMsg.isDisplayed(), "Validation message not displayed for invalid email");
        } catch (Exception e) {
            Assert.fail("Expected a validation error but none appeared");
        }
    }

    @AfterMethod
    public void teardown() {
        DriverFactory.quitDriver();
    }
}
