package pages;

import helpers.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;

import java.util.List;

public class BasePage {
    protected WebDriver driver;
    protected WaitHelper waitHelper;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    protected void click(By locator) {
        WebElement element = waitHelper.waitForClickable(locator);
        try {
            element.click();
        } catch (Exception e) {
            // Fallback to JS Click for Next.js SPA overlays
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected void type(By locator, String text) {
        WebElement element = waitHelper.waitForVisible(locator);
        // Ensure focus for React handlers
        click(locator);
        // Clear using robust Ctrl+A + Backspace instead of native clear()
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        
        // Type character-by-character for React masked inputs
        for (char c : text.toCharArray()) {
            element.sendKeys(String.valueOf(c));
            try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        // Hint: Tab out to trigger React blur/change events
        element.sendKeys(Keys.TAB);
    }
    
    protected String getText(By locator) {
        return waitHelper.waitForVisible(locator).getText();
    }
    
    protected boolean isDisplayed(By locator) {
        try {
            return waitHelper.waitForVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    protected List<WebElement> findElements(By locator) {
        waitHelper.waitForVisible(locator);
        return driver.findElements(locator);
    }
    
    protected void waitForSPAUpdate() {
        // Small stabilization wait occasionally needed for deep Next.js hydration
        waitHelper.waitForPageLoad();
    }
}
