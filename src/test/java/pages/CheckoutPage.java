package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By emailInput = By.cssSelector("input[type='email'], [name='email']");
    private final By passwordInput = By.cssSelector("input[type='password'], [name='password']");
    private final By createAccountBtn = By.xpath("//button[contains(., 'Create Account') or contains(., 'Sign Up') or contains(., 'Continue')]");
    
    private final By planOption = By.cssSelector(".plan-card, [data-testid='plan-option']");
    private final By selectPlanBtn = By.xpath("//button[contains(., 'Select Plan') or contains(., 'Continue')]");
    
    // Stripe Frame
    private final By stripeIframe = By.cssSelector("iframe[name^='__privateStripeFrame']");
    private final By cardNumberInput = By.cssSelector("input[name='cardnumber']");
    private final By cardExpiryInput = By.cssSelector("input[name='exp-date']");
    private final By cardCvcInput = By.cssSelector("input[name='cvc']");
    
    private final By submitPaymentBtn = By.xpath("//button[contains(., 'Pay') or contains(., 'Checkout') or contains(., 'Submit')]");

    public CheckoutPage(WebDriver driver) { super(driver); }

    public void createAccount(String email, String password) {
        type(emailInput, email);
        if (isDisplayed(passwordInput)) {
            type(passwordInput, password);
        }
    }

    public void clickCreateAccount() {
        click(createAccountBtn);
        waitForSPAUpdate();
    }
    
    public void selectPlan() {
        if (isDisplayed(planOption)) {
            click(planOption);
        }
    }

    public void clickSelectPlan() {
        click(selectPlanBtn);
        waitForSPAUpdate();
    }

    public boolean isPlanPageDisplayed() {
        return isDisplayed(planOption) || isDisplayed(selectPlanBtn);
    }
    
    public void enterStripeDetails(String cardNumber, String expiry, String cvc) {
        // Switch to stripe elements iframe
        waitHelper.waitForVisible(stripeIframe);
        driver.switchTo().frame(driver.findElement(stripeIframe));
        
        type(cardNumberInput, cardNumber);
        type(cardExpiryInput, expiry);
        type(cardCvcInput, cvc);
        
        driver.switchTo().defaultContent();
    }
    
    public void submitPayment() {
        click(submitPaymentBtn);
        waitForSPAUpdate();
    }
}
