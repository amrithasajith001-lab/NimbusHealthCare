package pages;

import helpers.FileUploadHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EnrollPage extends BasePage {

    private final By idUploadInput = By.cssSelector("input[type='file'][data-testid='id-upload'], input[name='id_photo'], input[type='file']");
    private final By bodyUploadInput = By.cssSelector("input[type='file'][data-testid='body-upload'], input[name='body_photo'], input[type='file']");
    
    private final By addressInput = By.cssSelector("input[name='address'], [data-testid='shipping-address']");
    private final By cityInput = By.cssSelector("input[name='city']");
    private final By zipInput = By.cssSelector("input[name='zip']");
    
    private final By finishBtn = By.xpath("//button[contains(., 'Finish') or contains(., 'Complete') or contains(., 'Submit')]");

    public EnrollPage(WebDriver driver) { super(driver); }

    public void uploadFiles(String idPath, String bodyPath) {
        try {
            // Ideally target the two different inputs specifically. Fallback tries to upload blindly.
            FileUploadHelper.uploadFile(driver, idUploadInput, idPath);
            waitHelper.sleep(500); // Simulate upload delay
            FileUploadHelper.uploadFile(driver, bodyUploadInput, bodyPath);
        } catch(Exception e) {
            System.out.println("Could not cleanly upload file. In actual SPA, the input[type=file] might be hidden strictly requiring unhiding via JS.");
        }
        waitForSPAUpdate();
    }
    
    public void enterShippingAddress(String address, String city, String zip) {
        type(addressInput, address);
        type(cityInput, city);
        type(zipInput, zip);
        click(finishBtn);
        waitForSPAUpdate();
    }
    
    public boolean isConfirmationDisplayed() {
        try {
            return isDisplayed(By.xpath("//*[contains(text(), 'Success') or contains(text(), 'confirmed') or contains(text(), 'Thank you')]"));
        } catch(Exception e) {
            return false;
        }
    }
}
