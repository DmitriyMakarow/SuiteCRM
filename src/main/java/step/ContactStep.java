package step;

import dto.Contact;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.AddContactPage;
import pages.ContactPage;

@Log4j2
public class ContactStep {

    WebDriver driver;
    AddContactPage addContactPage;

    public ContactStep(WebDriver driver) {
        this.driver = driver;
        addContactPage = new AddContactPage(driver);
    }

    public ContactPage createContact(Contact contact) {
        log.info("Adding new contact with positive data");
        addContactPage.open()
                .isPageOpened()
                .addNewContact(contact)
                .clickSave();
        return new ContactPage(driver);
    }
}
