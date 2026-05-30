package pages;

import dto.Account;
import dto.Contact;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import wrappers.*;

@Log4j2
public class AddContactPage extends BasePage {

    public AddContactPage(WebDriver driver) {
        super(driver);
    }

    public AddContactPage open() {
        log.info("AddContactPage opening");
        driver.get(BASE_URL + "Contacts&action=EditView&return_module=Contacts&return_action=DetailView");
        return this;
    }

    @Override
    public AddContactPage isPageOpened() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated
                    (By.xpath("//div[@id='sidebar_container']/descendant::" +
                            "div[contains(text(), 'Create Contact From vCard')]")));
        } catch (TimeoutException e) {
            log.error(e.getMessage());
            Assert.fail("Page isn't opened");
        }
        return this;
    }

    public AddContactPage addNewContact (Contact contact) {
        log.info("Adding new contact with name '{}'", contact.getFirstName().concat(" ").
                concat(contact.getLastName()));
        new DropdownSalutation(driver).selectSalutation(contact.getSalutation());
        new Input(driver, "First Name").write(contact.getFirstName());
        new Input(driver, "Last Name").write(contact.getLastName());
        new Input(driver, "Office Phone:").write(contact.getOfficePhone());
        new Input(driver, "Mobile").write(contact.getMobile());
        new Input(driver, "Job Title").write(contact.getJobTitle());
        new Input(driver, "Department").write(contact.getDepartment());
        new Input(driver, "Fax").write(contact.getFax());
        new Input(driver, "Account Name").write(contact.getAccountName());
        new Checkbox(driver, "Opted Out").checkCheckbox(contact.getOptedOut());
        new Checkbox(driver, "Invalid").checkCheckbox(contact.getInvalid());
        new AddressTextarea(driver, "Primary Address", "Address").write(contact.getAddress());
        new AddressTextarea(driver, "Other Address", "Other Address").write(contact.getOtherAddress());
        new AddressInput(driver, "Primary Address", "City").write(contact.getCity1());
        new AddressInput(driver, "Other Address", "City").write(contact.getCity2());
        new AddressInput(driver, "Primary Address", "State/Region").write(contact.getRegion1());
        new AddressInput(driver, "Other Address", "State/Region").write(contact.getRegion2());
        new AddressInput(driver, "Primary Address", "Postal Code").write(contact.getPostalCode1());
        new AddressInput(driver, "Other Address", "Postal Code").write(contact.getPostalCode2());
        new AddressInput(driver, "Primary Address", "Country").write(contact.getCountry1());
        new AddressInput(driver, "Other Address", "Country").write(contact.getCountry2());
        new Textarea(driver, "Description").write(contact.getDescription());
        new Dropdown(driver, "Lead Source").select(contact.getPartner());
        return this;
    }

    public ContactPage clickSave() {
        new SaveButton(driver).clickSaveJs();
        return new ContactPage(driver);
    }
}
