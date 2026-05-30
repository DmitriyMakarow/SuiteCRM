package tests;

import dto.Account;
import dto.Contact;
import dto.ContactFactory;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static java.lang.Thread.sleep;
import static org.testng.Assert.assertTrue;

public class AddContactTest extends BaseTest {

    Contact contact = Contact.builder()
            .salutation("Mr.")
            .firstName("Harrison")
            .lastName("Ford")
            .officePhone("+1234556789")
            .mobile("+976213145")
            .jobTitle("Manager")
            .department("Management")
            .fax("+36553635636")
            .accountName("test_account_name")
            .optedOut("Opted Out")
            .invalid("Invalid")
            .address("test_address")
            .otherAddress("otherAddress")
            .city1("city1")
            .city2("city2")
            .region1("region1")
            .region2("region2")
            .postalCode1("190000")
            .postalCode2("190001")
            .country1("country1")
            .country2("country2")
            .description("description")
            .partner("Partner")
            .build();

    Contact contact2 = Contact.builder()
            .mobile("+976213145")
            .jobTitle("Manager")
            .department("Management")
            .build();

    Contact contact3 = ContactFactory.getContact("Mr.", "Jimmy", "Hendrix",
            "Opted Out", "Invalid", "Partner");

    @Test
    public void checkAddNewContact() {
        loginStep.auth("will", "will")
                .isPageOpened();
        contactStep.createContact(contact3)
                .isPageOpened();
        String text = driver.findElement(By.className("module-title-text")).getText();
        assertTrue("Mr. Jimmy Hendrix".equalsIgnoreCase(text));
    }
}
