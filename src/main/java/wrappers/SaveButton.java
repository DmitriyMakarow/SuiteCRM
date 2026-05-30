package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;

@Log4j2
public class SaveButton {

    WebDriver driver;
    private final String SAVEBUTTON_PATTERN = "//*[@id='SAVE']";

    public SaveButton(WebDriver driver) {
        this.driver = driver;
    }

    public void jsClick(By locator) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(locator);
        js.executeScript("arguments[0].click();", element);
    }

    public void clickSaveJs() {
        log.info("Clicking 'Save button' with JavascriptExecutor");
        jsClick(By.xpath(SAVEBUTTON_PATTERN));
    }
}
