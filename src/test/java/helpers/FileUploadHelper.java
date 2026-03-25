package helpers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;

public class FileUploadHelper {

    public static void uploadFile(WebDriver driver, By fileInputLocator, String filePathRelOrAbs) {
        System.out.println("Uploading file: " + filePathRelOrAbs);
        WebElement uploadElement = driver.findElement(fileInputLocator);
        
        File file = new File(filePathRelOrAbs);
        if (!file.exists()) {
            throw new IllegalArgumentException("File not found at: " + file.getAbsolutePath());
        }
        
        // Use sendKeys to upload
        uploadElement.sendKeys(file.getAbsolutePath());
    }
    
    public static String getResourcePath(String relativeResourcePath) {
        return System.getProperty("user.dir") + "/src/test/resources/" + relativeResourcePath;
    }
}
