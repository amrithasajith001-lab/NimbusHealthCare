package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SafetyPage extends BasePage {

    private final By noRadios = By.cssSelector("input[value='no'], input[value='false'], [data-testid='answer-no']");
    private final By nextBtn = By.xpath("//button[contains(., 'Next') or contains(., 'Continue')]");
    
    public SafetyPage(WebDriver driver) { super(driver); }

    public void answerAllSafetyQuestionsAsNo() {
        // Iterate through any visible "No" radios and select them
        findElements(noRadios).forEach(el -> {
            try {
                if (!el.isSelected()) {
                    el.click();
                }
            } catch (Exception e) {
                // If standard click fails or element is intercepted
                waitHelper.sleep(100);
            }
        });
        
        click(nextBtn);
        waitForSPAUpdate();
    }
}
