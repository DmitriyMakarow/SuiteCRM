package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

@Log4j2
public class DropdownSalutation {

    WebDriver driver;
    private final String SELECTSALUTATION_PATTERN = "//*[@id='salutation']";

    public DropdownSalutation(WebDriver driver) {
        this.driver = driver;
    }

    public void selectSalutation(String option) {
        log.info("Selecting '{}' inside select", option);
        driver.findElement(By.xpath(SELECTSALUTATION_PATTERN)).click();
        driver.findElement(By.xpath(String.format(SELECTSALUTATION_PATTERN + "/option[contains(text(), '%s')]",
                option))).click();
    }
}
