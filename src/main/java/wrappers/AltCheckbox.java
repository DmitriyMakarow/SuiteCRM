package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class AltCheckbox {

    WebDriver driver;
    private final String ALTCHECKBOX_PATTERN = "//*[contains(@name, 'checkbox')]";

    public AltCheckbox(WebDriver driver) {
        this.driver = driver;
    }

    public void checkAltCheckbox() {
        log.info("Checking checkbox 'Copy address from left'");
        boolean isCheck = driver.findElements(By.xpath(ALTCHECKBOX_PATTERN)).get(0).isSelected();
        if (!isCheck) {
            driver.findElement(By.xpath(ALTCHECKBOX_PATTERN)).click();
        }
    }
}