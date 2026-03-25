package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class QuizPage extends BasePage {

    private final By landingTitle = By.xpath("//h1 | //*[not(self::script) and contains(., 'WeightWise')]");
    private final By startQuizBtn = By.xpath("//button[contains(., 'Find Your Program') or contains(., 'Start')]");
    
    private final By nextBtn = By.xpath("//button[normalize-space(.)='Continue']");
    
    // Phase 1: State, DOB, Sex, Metrics
    private final By stateSearchInput = By.cssSelector("input[placeholder='Search states...']");
    private final By dobInput = By.cssSelector("input[aria-label='Date of birth']");
    
    private final By heightFt = By.cssSelector("input[aria-label='Height in feet']");
    private final By heightIn = By.cssSelector("input[aria-label='Height in inches']");
    private final By weightInput = By.cssSelector("input[aria-label='Weight in pounds']");
    
    // Phase 2: Goals (Assuming it's a list of buttons or divs, "Lose weight" is a common one)
    private final By firstGoalOption = By.xpath("//button[contains(., 'Lose weight') or contains(@class, 'goal-option')]");
    
    // Phase 3: Experience
    private final By expNoFirstTime = By.xpath("//button[contains(., 'No') or contains(., 'first time')]");
    private final By expYesStopped = By.xpath("//button[contains(., 'Yes') or contains(., 'stopped')]");

    // Dynamic Conditional fields
    private final By medicationInput = By.cssSelector("input[name='medications'], textarea[name='medications'], input[aria-label*='medication']");
    private final By dosageInput = By.cssSelector("input[name='dosage'], input[aria-label*='dose']");
    private final By lastDoseInput = By.cssSelector("input[name='last_dose'], input[aria-label*='last dose']");
    private final By experienceTextInput = By.cssSelector("textarea[name='experience'], textarea");
    
    private final By chatHistory = By.cssSelector(".chat-history, [data-testid='chat-history']");

    public QuizPage(WebDriver driver) { super(driver); }

    public boolean isLandingPageLoaded() {
        return isDisplayed(landingTitle) || isDisplayed(startQuizBtn);
    }

    public void clickStartQuiz() {
        click(startQuizBtn);
        waitForSPAUpdate();
    }

    public void selectState(String stateName) {
        type(stateSearchInput, stateName);
        click(By.xpath("//button[contains(normalize-space(.), '" + stateName + "')]"));
        // Small stabilization for React state to enable the Continue button
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        click(nextBtn);
        waitForSPAUpdate();
    }

    public void enterDOB(String mm, String dd, String yyyy) {
        type(dobInput, mm + dd + yyyy);
        waitForSPAUpdate(); // Small wait for mask formatting to stabilize
    }

    public void selectSex() {
        click(By.xpath("//button[normalize-space(.)='Male']"));
        click(nextBtn);
        waitForSPAUpdate();
    }

    public void enterMetrics(String ft, String in, String weight) {
        type(heightFt, ft);
        type(heightIn, in);
        type(weightInput, weight);
        click(nextBtn);
        waitForSPAUpdate();
    }

    public void selectGoal() {
        try {
            click(firstGoalOption);
        } catch(Exception e) {
            // Fallback generic click
            click(By.xpath("(//button)[1]"));
        }
        click(nextBtn);
        waitForSPAUpdate();
    }

    public void selectExperienceFirstTime() {
        click(expNoFirstTime);
        click(nextBtn);
        waitForSPAUpdate();
    }
    
    public void selectExperienceYesStopped() {
        click(expYesStopped);
        click(nextBtn);
        waitForSPAUpdate();
    }
    
    public void fillConditionalMedicationDetails(String med, String dose, String lastDose, String exp) {
        if (isDisplayed(medicationInput)) type(medicationInput, med);
        if (isDisplayed(dosageInput)) type(dosageInput, dose);
        if (isDisplayed(lastDoseInput)) type(lastDoseInput, lastDose);
        if (isDisplayed(experienceTextInput)) type(experienceTextInput, exp);
        click(nextBtn);
        waitForSPAUpdate();
    }
    
    public boolean isConditionalMedicationFieldsDisplayed() {
        return isDisplayed(medicationInput);
    }
    
    public String getChatHistoryText() {
        return getText(chatHistory);
    }
}
