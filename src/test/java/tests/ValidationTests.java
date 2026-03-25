package tests;

import data.TestData;
import helpers.DriverFactory;
import helpers.DriverFactory;
import org.openqa.selenium.WebDriver;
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
        
        // Assert button is disabled for underage
        Assert.assertFalse(quizPage.isContinueEnabled(), "Continue button should be disabled for underage DOB");
        
        // Assert error message
        Assert.assertTrue(quizPage.getChatHistoryText().contains("must be 18") || 
                          quizPage.getChatHistoryText().toLowerCase().contains("sorry"), 
                          "Underage validation message not found in chat");
    }

    @Test
    public void testNegativeWeightValidation() {
        quizPage.clickStartQuiz();
        quizPage.selectState("Texas");
        quizPage.enterDOB(TestData.VALID_DOB_MM, TestData.VALID_DOB_DD, TestData.VALID_DOB_YYYY);
        quizPage.selectSex();
        
        quizPage.enterMetrics(TestData.VALID_HEIGHT_FT, TestData.VALID_HEIGHT_IN, TestData.INVALID_WEIGHT);
        
        // Assert button is disabled for negative weight
        Assert.assertFalse(quizPage.isContinueEnabled(), "Continue button should be disabled for negative weight");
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
        
        // For email, the app might use HTML5 validation or a specific error message
        Assert.assertFalse(checkoutPage.isPlanPageDisplayed(), "Should not proceed to plan page with invalid email");
    }

    @AfterMethod
    public void teardown() {
        DriverFactory.quitDriver();
    }
}
