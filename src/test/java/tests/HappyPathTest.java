package tests;

import data.TestData;
import helpers.DriverFactory;
import helpers.FileUploadHelper;
import helpers.TestDataGenerator;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.EnrollPage;
import pages.QuizPage;
import pages.SafetyPage;

public class HappyPathTest {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.initDriver("chrome");
        driver.get(TestData.BASE_URL);
    }

    @Test
    public void testFullCheckoutFlow() {
        QuizPage quizPage = new QuizPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        SafetyPage safetyPage = new SafetyPage(driver);
        EnrollPage enrollPage = new EnrollPage(driver);

        // 1. Landing
        Assert.assertTrue(quizPage.isLandingPageLoaded(), "Landing page did not load");
        quizPage.clickStartQuiz();

        // 2. Phase 1: Intake
        quizPage.selectState("Texas");
        quizPage.clickContinue();
        
        quizPage.enterDOB(TestData.VALID_DOB_MM, TestData.VALID_DOB_DD, TestData.VALID_DOB_YYYY);
        quizPage.selectSex();
        quizPage.clickContinue();
        
        quizPage.enterMetrics(TestData.VALID_HEIGHT_FT, TestData.VALID_HEIGHT_IN, TestData.VALID_WEIGHT);
        quizPage.clickContinue();

        // 3. Phase 2: Goal
        quizPage.selectGoal();
        quizPage.clickContinue();

        // 4. Phase 3: Experience & Checkout
        quizPage.selectExperienceFirstTime();
        quizPage.clickContinue();
        
        String email = TestDataGenerator.generateRandomEmail();
        checkoutPage.createAccount(email, "TestPwd123!");
        checkoutPage.selectPlan();
        checkoutPage.enterStripeDetails(TestData.STRIPE_VALID_CARD, TestData.STRIPE_EXPIRY, TestData.STRIPE_CVC);
        checkoutPage.submitPayment();

        // 5. Phase 4: Safety
        safetyPage.answerAllSafetyQuestionsAsNo();

        // 6. Phase 5: Enrollment files & shipping
        String idPath = FileUploadHelper.getResourcePath("testdata/id.png");
        String bodyPath = FileUploadHelper.getResourcePath("testdata/body.png");
        
        enrollPage.uploadFiles(idPath, bodyPath);
        enrollPage.enterShippingAddress("123 Main St", "Austin", "73301");

        // 7. Assertion
        Assert.assertTrue(enrollPage.isConfirmationDisplayed(), "Final confirmation page was not displayed");
    }

    @AfterMethod
    public void teardown() {
        DriverFactory.quitDriver();
    }
}
