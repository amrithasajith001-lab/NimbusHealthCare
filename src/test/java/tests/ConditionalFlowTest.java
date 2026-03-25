package tests;

import data.TestData;
import helpers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.QuizPage;

public class ConditionalFlowTest {
    private WebDriver driver;
    private QuizPage quizPage;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.initDriver("chrome");
        driver.get(TestData.BASE_URL);
        quizPage = new QuizPage(driver);
        
        // Navigation up to Phase 3
        quizPage.clickStartQuiz();
        quizPage.selectState("Texas");
        quizPage.clickContinue();
        quizPage.enterDOB(TestData.VALID_DOB_MM, TestData.VALID_DOB_DD, TestData.VALID_DOB_YYYY);
        quizPage.selectSex();
        quizPage.clickContinue();
        quizPage.enterMetrics(TestData.VALID_HEIGHT_FT, TestData.VALID_HEIGHT_IN, TestData.VALID_WEIGHT);
        quizPage.clickContinue();
        quizPage.selectGoal();
        quizPage.clickContinue();
    }

    @Test
    public void testConditionalFieldsAppearWhenStopped() {
        quizPage.selectExperienceYesStopped();
        
        // Verify dynamic fields appeared
        Assert.assertTrue(quizPage.isConditionalMedicationFieldsDisplayed(), "Medication conditional fields did not appear");
        
        // Fill them
        quizPage.fillConditionalMedicationDetails("Wegovy", "2.4mg", "2 months ago", "Had side effects");
        
        // Verify chat history has it
        String history = quizPage.getChatHistoryText();
        Assert.assertTrue(history.contains("Wegovy"), "Chat history did not contain medication detail");
    }
    
    @Test
    public void testConditionalFieldsHiddenWhenFirstTime() {
        quizPage.selectExperienceFirstTime();
        
        // Verify we are moving past, meaning medication fields didn't block or appear
        Assert.assertFalse(quizPage.isConditionalMedicationFieldsDisplayed(), "Medication fields appeared when they should not have");
    }

    @AfterMethod
    public void teardown() {
        DriverFactory.quitDriver();
    }
}
