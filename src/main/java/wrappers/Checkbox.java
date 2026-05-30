package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class Checkbox {

    WebDriver driver;
    String label;
    private final String CHECKBOX_PATTERN = "//label[text()='%s']/following-sibling::" +
            "div//*[contains(@value, 'emailAddress0')]";

    public Checkbox(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void checkCheckbox(String checkboxOption) {
        log.info("Checking '{}' in checkbox", label);
        boolean isCheck = driver.findElements(By.xpath(String.format(CHECKBOX_PATTERN, label))).get(0).isSelected();
        if (!isCheck) {
            driver.findElement(By.xpath(String.format(CHECKBOX_PATTERN, label))).click();
        }
    }
}
