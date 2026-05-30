package pages;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import wrappers.*;

import static java.lang.Thread.sleep;

@Log4j2
public class AddAccountPage extends BasePage {

    public AddAccountPage(WebDriver driver) {
        super(driver);
    }

    public AddAccountPage open() {
        log.info("AddAccountPage opening");
        driver.get(BASE_URL + "Accounts&action=EditView&return_module=Accounts&return_action=DetailView");
        return this;
    }

    @Override
    public AddAccountPage isPageOpened() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated
                    (By.xpath("//div[@id='sidebar_container']" +
                            "/descendant::div[contains(text(), 'Create Account')]")));
        } catch (TimeoutException e) {
            log.error(e.getMessage());
            Assert.fail("Page isn't opened");
        }
        return this;
    }

    public AddAccountPage addNewAccount(Account account) {
        log.info("Adding new account with name: '{}'", account.getName());
        new Checkbox(driver, "Opted Out").checkCheckbox(account.getOptedOut());
        new Checkbox(driver, "Invalid").checkCheckbox(account.getInvalid());
        new Input(driver, "Name").write(account.getName());
        new Input(driver, "Office Phone").write(account.getPhone());
        new Input(driver, "Fax").write(account.getFax());
        new Input(driver, "Website").write(account.getWebsite());
        new AddressTextarea(driver, "Billing Address", "Street").write(account.getStreet1());
        new AddressTextarea(driver, "Shipping Address", "Street").write(account.getStreet2());
        new AddressInput(driver, "Billing Address", "City").write(account.getCity1());
        new AddressInput(driver, "Shipping Address", "City").write(account.getCity2());
        new AddressInput(driver, "Billing Address", "State/Region").write(account.getRegion1());
        new AddressInput(driver, "Shipping Address", "State/Region").write(account.getRegion2());
        new AddressInput(driver, "Billing Address", "Postal Code").write(account.getPostalCode1());
        new AddressInput(driver, "Shipping Address", "Postal Code").write(account.getPostalCode2());
        new AddressInput(driver, "Billing Address", "Country").write(account.getCountry1());
        new AddressInput(driver, "Shipping Address", "Country").write(account.getCountry2());
        new Input(driver, "Employees").write(account.getEmployees());
        new Textarea(driver, "Description").write(account.getDescription());
        new Dropdown(driver, "Type").select(account.getType());
        new Dropdown(driver, "Industry").select(account.getIndustry());
        new Input(driver, "Annual Revenue").write(account.getAnnualRevenue());
        return this;
    }

    public AccountPage clickSave() {
        new SaveButton(driver).clickSaveJs();
        return new AccountPage(driver);
    }
}
